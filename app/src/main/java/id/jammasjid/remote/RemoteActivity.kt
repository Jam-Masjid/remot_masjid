package id.jammasjid.remote

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.ValueCallback
import android.webkit.JavascriptInterface
import android.util.AtomicFile
import org.json.JSONObject
import java.io.File
import java.security.MessageDigest
import java.security.SecureRandom
import java.net.URI
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient

class RemoteActivity : Activity() {
    private lateinit var remoteWebView: WebView
    private var pageReady = false
    private var fileCallback: ValueCallback<Array<Uri>>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val webView = WebView(this).also { remoteWebView = it }
        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            allowFileAccess = false
            allowContentAccess = true
        }
        webView.addJavascriptInterface(CloudCredentialStore(this), "RemotCloud")
        webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, request: android.webkit.WebResourceRequest): Boolean {
                return true // Only the bundled main document may execute; never load external frames.
            }
            override fun onPageFinished(view: WebView, url: String) {
                pageReady = true
                reconnectRemote()
            }
        }
        webView.webChromeClient = object : WebChromeClient() {
            override fun onShowFileChooser(
                webView: WebView?,
                filePathCallback: ValueCallback<Array<Uri>>?,
                fileChooserParams: FileChooserParams?
            ): Boolean {
                fileCallback?.onReceiveValue(null)
                fileCallback = filePathCallback
                val isVideo = fileChooserParams?.acceptTypes?.any { it.startsWith("video/") || it.contains(".mp4") } == true
                val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
                    addCategory(Intent.CATEGORY_OPENABLE)
                    type = if (isVideo) "video/mp4" else "image/*"
                    putExtra(Intent.EXTRA_ALLOW_MULTIPLE, !isVideo)
                }
                return try {
                    @Suppress("DEPRECATION")
                    startActivityForResult(Intent.createChooser(intent, if (isVideo) "Pilih Video Masjid" else "Pilih Foto Masjid"), 2001)
                    true
                } catch (_: Exception) {
                    fileCallback = null
                    false
                }
            }
        }
        setContentView(webView)
        // Trusted bundled HTML with a normal HTTP origin for cross-origin LAN/HTTPS fetch.
        val html = assets.open("remote.html").bufferedReader().use { it.readText() }
        webView.loadDataWithBaseURL("http://remote.smartmasjid.local/", html, "text/html", "UTF-8", null)
    }

    override fun onResume() {
        super.onResume()
        if (::remoteWebView.isInitialized) {
            remoteWebView.onResume()
            reconnectRemote()
        }
    }

    private fun reconnectRemote() {
        if (!pageReady || !::remoteWebView.isInitialized) return
        val prefix = localSubnet()?.let { JSONObject.quote(it) } ?: "null"
        remoteWebView.evaluateJavascript("window.onRemoteResume && window.onRemoteResume(" + prefix + ")", null)
    }

    private fun localSubnet(): String? {
        return try {
            val interfaces = java.net.NetworkInterface.getNetworkInterfaces()
            while (interfaces.hasMoreElements()) {
                val network = interfaces.nextElement()
                if (!network.isUp || network.isLoopback || !network.name.startsWith("wlan")) continue
                for (address in network.interfaceAddresses) {
                    if (address.address is java.net.Inet4Address && address.networkPrefixLength.toInt() == 24) {
                        return address.address.hostAddress?.substringBeforeLast('.')
                    }
                }
            }
            null
        } catch (_: Exception) { null }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 2001) {
            val uris = mutableListOf<Uri>()
            if (resultCode == RESULT_OK && data != null) {
                val clip = data.clipData
                if (clip != null) {
                    for (i in 0 until clip.itemCount) {
                        clip.getItemAt(i).uri?.let { uris.add(it) }
                    }
                } else {
                    data.data?.let { uris.add(it) }
                }
            }
            fileCallback?.onReceiveValue(uris.toTypedArray())
            fileCallback = null
        }
    }
}


/** Native app-private, non-backed-up device credentials. Never store the credential in WebView localStorage. */
class CloudCredentialStore(activity: Activity) {
    private val file = AtomicFile(File(activity.noBackupFilesDir, "masjid_online_session.json"))
    private val tokenPattern = Regex("[a-zA-Z0-9_-]{32,256}")
    private fun hex(value: ByteArray) = value.joinToString("") { "%02x".format(it.toInt() and 0xff) }

    @Synchronized @JavascriptInterface
    fun load(): String = try {
        val data = JSONObject(String(file.readFully(), Charsets.UTF_8))
        if (!valid(data.optString("base"), data.optString("secret"))) "{}" else data.toString()
    } catch (_: Exception) { "{}" }

    @JavascriptInterface
    fun newPairing(): String {
        val bytes = ByteArray(32).also { SecureRandom().nextBytes(it) }
        val secret = "pm_" + hex(bytes)
        val hash = hex(MessageDigest.getInstance("SHA-256").digest(secret.toByteArray(Charsets.UTF_8)))
        return JSONObject().put("secret", secret).put("hash", hash).toString()
    }

    @Synchronized @JavascriptInterface
    fun save(base: String, secret: String): Boolean {
        if (!valid(base, secret)) return false
        var stream: java.io.FileOutputStream? = null
        return try {
            val output = file.startWrite()
            stream = output
            output.write(JSONObject().put("base", base).put("secret", secret).toString().toByteArray(Charsets.UTF_8))
            file.finishWrite(output)
            true
        } catch (_: Exception) {
            stream?.let { file.failWrite(it) }
            false
        }
    }

    @Synchronized @JavascriptInterface
    fun forget() { file.delete() }

    private fun valid(base: String, secret: String): Boolean = try {
        val uri = URI(base)
        uri.scheme == "https" && !uri.host.isNullOrBlank() && uri.userInfo == null &&
            uri.port == -1 && uri.query == null && uri.fragment == null &&
            (uri.path.isNullOrEmpty() || uri.path == "/") && tokenPattern.matches(secret)
    } catch (_: Exception) { false }
}
