# Pertemuan 7 - Data Storage & Data Persistence
# Pertemuan 7 - Data Storage & Data Persistence

Mata kuliah: Programming Languages (Kelas 2A, Periode 2024/2025 Genap)  
Dosen pengajar: Elika Thea Kirana, S.T., M.Kom.  

Tugas: mengerjakan latihan Materi 07-01 (Latihan 1 & 2) dan Materi 07-02 (Proyek 1: Aplikasi Catatan Harian, Proyek 2: Aplikasi Validasi Login) serta membuat laporan.

## Isi Repository

| Folder | Keterangan |
| :--- | :--- |
| `latihan-storage-2354/` | Materi 07-01 — Latihan 1 & 2 (Internal & External Storage) |
| `aplikasi-catatan-harian-2354/` | Materi 07-02 Proyek 1 — Aplikasi Catatan Harian berbasis internal storage |
| `laporan/LAP07_2354.pdf` | Laporan lengkap praktikum |

*(Catatan: Proyek 2 Aplikasi Validasi Login belum disertakan dalam folder proyek karena file `main validasi login.zip` pada arsip pengumpulan berisi salinan proyek `AplikasiCatatanHarian_2354`.)*

---

## Rincian Latihan & Proyek

### 1. Latihan Storage (`latihan-storage-2354`)
* **Navigasi Utama:** Halaman awal (`MainActivity`) menyediakan tombol navigasi menuju `InternalActivity` dan `ExternalActivity` dengan tata letak `LinearLayout` bertema ungu pastel serta tombol membulat (`rounded_button` & `btn_rounded`).
* **Internal Storage (`InternalActivity`):** Mengelola file privat `file_internal.txt` menggunakan `openFileOutput(..., MODE_PRIVATE)`, `openFileInput`, dan `deleteFile` untuk membuat, mengubah, membaca, serta menghapus isi file lengkap dengan notifikasi `Toast` dan penanganan `IOException`.
* **External Storage (`ExternalActivity`):** Menyediakan halaman khusus (`activity_external.xml`) sebagai pengenalan antarmuka dan alur penyimpanan eksternal.

![Latihan Storage 1](screenshots/latihan-storage-1.png)
![Latihan Storage 2](screenshots/latihan-storage-2.png)

### 2. Proyek 1: Aplikasi Catatan Harian (`aplikasi-catatan-harian-2354`)
* **Splash Screen & Beranda:** Menampilkan `SplashScreen` selama 3 detik (`Handler.postDelayed` dan `finish()`) sebelum masuk ke `MainActivity` yang memuat daftar file dari direktori internal (`getFilesDir()`) ke dalam `ListView` melalui `ArrayAdapter` dan memperbaruinya saat `onResume()`.
* **Tambah, Lihat & Hapus Catatan:** `InsertAndViewActivity` menggunakan `ScrollView` dan `LinearLayout` untuk menginput nama file serta isi catatan, menyimpan data secara lokal dengan `MODE_PRIVATE`, membuka kembali catatan yang diklik dari daftar melalui `Intent` (`filename`), serta menghapus file berdasarkan nama.

![Catatan Harian 1](screenshots/catatan-harian-1.png)
![Catatan Harian 2](screenshots/catatan-harian-2.png)

### 3. Catatan Pembahasan Proyek 2: Aplikasi Validasi Login
* **Alur Autentikasi & Navigasi:** Berdasarkan laporan praktikum, alur aplikasi mencakup *splash screen*, halaman *login* (`username` dan `password`) dengan umpan balik `Toast` saat validasi gagal, halaman *register* untuk pendaftaran akun baru, serta `MainActivity` bertema biru tua (`#0D3B66`) dengan logo Mumtaz, pesan sambutan berbasis `getIntent().getStringExtra("username")`, dan tombol `LOGOUT`.

![Validasi Login 1](screenshots/validasi-login-1.png)
![Validasi Login 2](screenshots/validasi-login-2.png)

*(Pastikan nama file pada bagian `screenshots/...png` disesuaikan dengan nama file gambar yang kamu unggah ke folder `screenshots/`.)*

---

## Cara Menjalankan

1. Clone repository ini ke komputer lokal.
2. Buka folder proyek (`latihan-storage-2354` atau `aplikasi-catatan-harian-2354`) di Android Studio.
3. Tunggu proses Gradle *sync* selesai, lalu jalankan aplikasi pada emulator atau perangkat Android.
Mata kuliah: Programming Languages (Kelas 2A, Periode 2024/2025 Genap)
Dosen pengajar: Elika Thea Kirana, S.T., M.Kom.

Tugas: mengerjakan latihan Materi 07-01 (Latihan 1 & 2) dan Materi 07-02 (Proyek 1: Aplikasi Catatan Harian, Proyek 2: Aplikasi Validasi Login) serta membuat laporan.

## Isi

| Folder | Keterangan |
|---|---|
| `latihan-storage-2354/` | Materi 07-01 - Latihan 1 & 2 (Internal/External Storage) |
| `aplikasi-catatan-harian-2354/` | Materi 07-02 Proyek 1 - Aplikasi Catatan Harian |
| `laporan/LAP07_2354.pdf` | Laporan tugas |

*(Catatan: Proyek 2 Aplikasi Validasi Login belum disertakan karena file `main validasi login.zip` pada arsip pengumpulan berisi salinan proyek `AplikasiCatatanHarian_2354`.)*

## Cara menjalankan
1. Clone repository ini.
2. Buka folder proyek (`latihan-storage-2354` atau `aplikasi-catatan-harian-2354`) di Android Studio.
3. Tunggu Gradle sync selesai, lalu Run pada emulator atau perangkat Android.
