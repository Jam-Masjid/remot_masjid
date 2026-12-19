# Remot Masjid — versi pengembangan Modern Online
Gunakan bersama APK Jam Masjid dari branch development/modern-online.
- Tab Wi-Fi lokal: semua pengaturan lama, upload foto dan pencarian berdasarkan subnet Wi-Fi /24 HP jika dapat diketahui; IP manual masih tersedia.
- Tab Online: masukkan alamat Cloudflare Worker dan REMOTE_TOKEN, muat status dan snapshot dari TV, ubah informasi. Status antrean tidak dianggap diterapkan sampai TV mengirim konfirmasi.
- Mode online hanya untuk pengumuman, teks berjalan, laporan, petugas Jumat, kajian, dan mode layar. Pengaturan lain menggunakan LAN.
- Token online tidak disimpan di localStorage, dan PIN LAN tidak dikirim ke Worker.
- Panduan Cloudflare: https://github.com/Jam-Masjid/Jam_Masjid-pembaruan-file/tree/development/modern-online/cloudflare
- Build debug dari menu Actions; pilih branch development/modern-online. Uji APK di perangkat asli sebelum merge.
