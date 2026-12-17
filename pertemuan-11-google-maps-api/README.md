# Pertemuan 11 - Google Maps API

Mata kuliah: Programming Languages (Kelas 2A, Periode 2024/2025 Genap)
Dosen pengajar: Elika Thea Kirana, S.T., M.Kom.

Tugas: mengerjakan proyek Guided Google Maps API dan menambahkan fitur eksplorasi (lokasi saya / Fused Location Provider, pencarian lokasi dengan Geocoding, reverse geocoding saat klik peta, custom marker icon, serta penyimpanan lokasi dengan Room).

## Isi

| Folder | Keterangan |
|---|---|
| `mapsapi_2354/main/` | Kode sumber & resource (`MapsActivity.java`, `AppDatabase.java`, `LocationDao.java`, `LocationEntity.java`, `activity_maps.xml`, `custom_marker.png`, dll.) |
| `screenshots/` | Screenshot hasil aplikasi dan cuplikan kode |

*(Catatan keamanan: nilai API key pada `mapsapi_2354/main/res/values/google_maps_api.xml` diganti menjadi `YOUR_GOOGLE_MAPS_API_KEY`, dan laporan/gambar yang menampilkan API key asli tidak diunggah ke repository.)*

## Cuplikan Hasil Aplikasi

![Hasil 1](screenshots/Gambar%20WhatsApp%202025-06-25%20pukul%2003.55.57_740d9984.jpg)

## Cara menjalankan
1. Clone repository ini dan buat proyek Android Studio (atau salin folder `mapsapi_2354/main/` ke `app/src/main/`).
2. Isi `google_maps_api.xml` dengan Google Maps API Key Anda sendiri.
3. Sync Gradle dan Run pada emulator atau perangkat Android.
