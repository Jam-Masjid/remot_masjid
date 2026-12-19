# Remot Masjid — versi pengembangan Modern Online
Gunakan bersama APK Jam Masjid dari branch development/modern-online.
- Tab Wi-Fi lokal: semua pengaturan lama, upload foto dan pencarian berdasarkan subnet Wi-Fi /24 HP jika dapat diketahui; IP manual masih tersedia.
- Tab Online: alamat Cloudflare sudah terisi. Pairing melalui Wi-Fi lokal membuat credential per HP; cocokkan fingerprint pada TV dan HP lalu tekan Izinkan di TV. Akses tersimpan secara privat di APK dan koneksi otomatis dibuka kembali. REMOTE_TOKEN manual masih tersedia sebagai cadangan. Status antrean tidak dianggap diterapkan sampai TV mengirim konfirmasi.
- Mode online hanya untuk pengumuman, teks berjalan, laporan, petugas Jumat, kajian, dan mode layar. Pengaturan lain menggunakan LAN.
- Token online tidak disimpan di localStorage dan credential hasil pairing tidak dikirim ke LAN. PIN LAN tidak dikirim ke Worker. Pilih Wi-Fi lokal saat internet putus. Untuk mencabut akses server, pilih Kelola akses remot pada TV.
- Panduan Cloudflare: https://github.com/Jam-Masjid/Jam_Masjid-pembaruan-file/tree/development/modern-online/cloudflare
- Build debug dari menu Actions; pilih branch development/modern-online. Uji APK di perangkat asli sebelum merge.
