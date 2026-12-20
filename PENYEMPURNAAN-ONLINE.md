# Remot Masjid — versi pengembangan Modern Online
Gunakan bersama APK Jam Masjid dari branch development/modern-online.
- Tab Wi-Fi lokal: semua pengaturan lama, upload foto dan pencarian berdasarkan subnet Wi-Fi /24 HP jika dapat diketahui; IP manual masih tersedia.
- Tab Online: alamat Cloudflare sudah terisi. Pairing melalui Wi-Fi lokal membuat credential per HP; cocokkan fingerprint pada TV dan HP lalu tekan Izinkan di TV. Akses tersimpan secara privat di APK dan koneksi otomatis dibuka kembali. REMOTE_TOKEN manual masih tersedia sebagai cadangan. Status antrean tidak dianggap diterapkan sampai TV mengirim konfirmasi.
- Mode online hanya untuk pengumuman, teks berjalan, laporan, petugas Jumat, kajian, dan mode layar. Pengaturan lain menggunakan LAN.
- Token online tidak disimpan di localStorage dan credential hasil pairing tidak dikirim ke LAN. PIN LAN tidak dikirim ke Worker. Pilih Wi-Fi lokal saat internet putus. Untuk mencabut akses server, pilih Kelola akses remot pada TV.
- Panduan Cloudflare: https://github.com/Jam-Masjid/Jam_Masjid-pembaruan-file/tree/development/modern-online/cloudflare
- Build debug dari menu Actions; pilih branch development/modern-online. Uji APK di perangkat asli sebelum merge.

## Pilihan desain frame TV

- Enam desain asli: Modern Hijau (default lama), Panorama Terang, Panel Kiri, Panel Kanan, Analog Klasik, dan Digital Besar.
- TV: Pengaturan → Desain frame TV → pilih pratinjau → Simpan Pengaturan.
- Remot: pada Wi-Fi lokal pilih Identitas Masjid & Mode Layar; untuk jarak jauh pilih Desain frame TV pada tab Online dan kirim perubahan. Preview adalah ilustrasi susunan, bukan foto masjid sebenarnya.
- Frame tersimpan bersama konfigurasi; jadwal salat, teks, foto, slide informasi, mode YouTube, iqomah dan akses online tetap menggunakan data yang sama. Jika TV lama belum mendukung frame, pilihan pada remot dinonaktifkan sampai TV diperbarui.

## Aktivasi Token Manager
TV dapat diaktifkan dengan kode sekali pakai dari Token Manager tanpa token Cloudflare manual. Alur pairing PIN Wi-Fi dan persetujuan TV tetap sama; akun HP tersimpan privat. Jika mengganti TV, lupakan akses online lama terlebih dahulu.
