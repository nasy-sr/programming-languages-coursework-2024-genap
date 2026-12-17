# Pertemuan 11 - Google Maps API

Mata kuliah: Programming Languages (Kelas 2A, Periode 2024/2025 Genap)  
Dosen pengajar: Elika Thea Kirana, S.T., M.Kom.  

Tugas: membangun aplikasi peta interaktif menggunakan Google Maps API beserta pencarian lokasi, pelacakan posisi pengguna, dan modifikasi antarmuka serta fitur, lalu menyusun laporan praktikum.

## Isi Repository

| Folder | Keterangan |
| :--- | :--- |
| `google-maps-api-2354/` | Aplikasi peta interaktif berbasis Google Maps API (`com.example.mapsapi_2354`) |
| `laporan/LAP10_2354.pdf` | Laporan lengkap praktikum |

---

## Rincian Fitur & Modifikasi

* **Layout & Tema UI (`activity_maps.xml`):** Menggunakan `RelativeLayout` dengan latar belakang ungu lembut (`@color/soft_purple` / `#EDE7F6`), kolom pencarian `AutoCompleteTextView` (`Cari lokasi...`), tombol `Cari` dan `Lokasi Saya` berbentuk membulat (`@drawable/rounded_button`), serta `FrameLayout` untuk menampung `SupportMapFragment`.
* **Pencarian & Reverse Geocoding (`MapsActivity`):** Menggunakan `Geocoder` untuk menerjemahkan nama lokasi menjadi koordinat dan menggerakkan kamera peta, menampilkan notifikasi saat lokasi tidak ditemukan, serta melakukan *reverse geocoding* untuk menampilkan alamat saat pengguna menekan titik pada peta.
* **Pelacakan Lokasi & Marker Kustom:** Mengintegrasikan `FusedLocationProviderClient` dan izin `ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION`, serta `INTERNET` untuk menampilkan posisi pengguna, menggunakan warna/ikon *marker* kustom, dan menyimpan API Key pada `google_maps_api.xml`.

![Hasil Aplikasi Google Maps API](screenshots/google-maps-api.jpg)


---

## Cara Menjalankan

1. Clone repositori ini ke komputer lokal.
2. Buka folder proyek `google-maps-api-2354` di Android Studio.
3. Pastikan API Key Google Maps sudah terpasang di `google_maps_api.xml` dan izin lokasi aktif, tunggu proses Gradle *sync* selesai, lalu jalankan pada perangkat atau emulator Android.
