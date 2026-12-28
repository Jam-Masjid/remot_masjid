# Catatan pembaruan Remote Jam Masjid


## 28 Desember 2026 — APK pembaruan tanpa bentrok
- Pertahankan applicationId dan sertifikat permanen: TV `id.jammasjid.digital`, Remote `id.jammasjid.remote`.
- Naikkan jalur versi ke TV 1.2.x (versionCode 200 + nomor run GitHub) dan Remote 1.1.x (100 + nomor run). Versi terverifikasi sebelumnya: TV 133 dan Remote 34.
- Workflow menolak APK bila sertifikat permanen tidak cocok, package ID salah, nomor versi salah atau tidak melampaui build rilis sebelumnya. APK resmi: JamMasjid-TV-UPDATE.apk dan Remote-JamMasjid-UPDATE.apk.
- Instal menimpa APK permanen lama, jangan uninstall atau hapus penyimpanan; data, pengaturan dan pairing tidak diubah oleh pembaruan ini. APK debug atau APK lama bertanda tangan lain tidak bisa ditimpa tanpa kunci yang sama; bila Android menolak, berhenti dan periksa APK lama terlebih dahulu.
- Belum diuji pemasangan langsung pada TV/HP pemilik. Tidak mengubah kode layar, fitur, pairing, Cloudflare maupun kunci.
