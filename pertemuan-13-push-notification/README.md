# Pertemuan 13 - Push Notification (Firebase Cloud Messaging)

Mata kuliah: Programming Languages (Kelas 2A, Periode 2024/2025 Genap)
Dosen pengajar: Elika Thea Kirana, S.T., M.Kom.

Tugas: mengimplementasikan Push Notification menggunakan Firebase Cloud Messaging (`FirebaseMessagingService`, `NotificationManager` & channel, pengambilan FCM Token, serta pengiriman notifikasi via Firebase Console).

## Isi

| Folder | Keterangan |
|---|---|
| `push_notification_2354/main/` | Kode sumber & resource (`MainActivity.java`, `MyFirebaseMessagingService.java`, `AndroidManifest.xml`, `activity_main.xml`, dll.) |
| `screenshots/` | Screenshot hasil notifikasi, konfigurasi Firebase, dan kode |
| `laporan/LAP13_2354.pdf` | Laporan tugas |

## Cuplikan Hasil Aplikasi

![Push Notification](screenshots/Gambar%20WhatsApp%202025-07-06%20pukul%2014.31.01_f8ada376.jpg)

## Cara menjalankan
1. Buat proyek Android Studio baru dan salin isi `push_notification_2354/main/` ke `app/src/main/`.
2. Tambahkan file `google-services.json` dari Firebase Console Anda ke folder `app/`.
3. Pastikan dependency `firebase-messaging` sudah terpasang di `build.gradle`, lalu Run pada emulator/perangkat.
