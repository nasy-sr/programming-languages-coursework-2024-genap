# Pertemuan 5 - Aplikasi Input Nama, Kalkulator, dan List View

Mata kuliah: Programming Languages (Kelas 2A, Periode 2024/2025 Genap)  
Dosen pengajar: Elika Thea Kirana, S.T., M.Kom.  

Tugas: mengerjakan latihan pada Materi 05-02 (Aplikasi Input Nama, Aplikasi Kalkulator, dan Aplikasi List View), melakukan modifikasi antarmuka serta validasi input, dan menyusun laporan praktikum.

## Isi Repository

| Folder | Keterangan |
| :--- | :--- |
| `inputnama_2354/` | Aplikasi sapaan pengguna dengan validasi input dan kustomisasi antarmuka |
| `kalkulator_2354/` | Aplikasi kalkulator aritmatika dasar dengan penanganan pembagian nol |
| `listview_2354/` | Aplikasi daftar 30 negara berbasis `ListView` dan `ArrayAdapter` dengan fitur pencarian |
| `laporan/LAP01_2354.pdf` | Laporan lengkap praktikum |

## Rincian Fitur & Modifikasi

### 1. Aplikasi Input Nama (`inputnama_2354`)
* **Validasi Input:** Memastikan kolom tidak kosong, panjang karakter minimal 3 huruf, serta hanya menerima karakter huruf dan spasi menggunakan *regular expression* (`[a-zA-Z\s]+`).
* **Modifikasi UI:** Menggunakan latar belakang gradasi ungu-biru, *font* kustom `Comfortaa Regular`, tombol berbentuk *rounded* (`@drawable/rounded_button`), serta penambahan emotikon pada label, tombol, dan pesan sapaan.
* **Reset Data:** Tombol **Hapus** untuk mengosongkan kolom input dan teks hasil secara bersamaan.

![Tampilan Aplikasi Input Nama](screenshots/inputnama.jpeg)

### 2. Aplikasi Kalkulator (`kalkulator_2354`)
* **Operasi & Validasi:** Mendukung perhitungan penjumlahan (`+`), pengurangan (`-`), perkalian (`×`), dan pembagian (`÷`) menggunakan tipe data `double`. Dilengkapi validasi untuk mencegah input kosong serta penanganan pembagian dengan angka nol (*division by zero*) melalui notifikasi `Toast`.
* **Modifikasi UI:** Tema warna ungu pastel yang seragam pada bidang input dan tampilan hasil, tombol operasi berbentuk bundar dengan efek gradasi ungu tua, serta ikon sapu pada tombol **Bersihkan**.

![Tampilan Aplikasi Kalkulator](screenshots/kalkulator.jpeg)

### 3. Aplikasi List View (`listview_2354`)
* **Daftar & Pencarian:** Menampilkan daftar 30 nama negara secara vertikal menggunakan `custom_list_item` dan menyediakan kolom pencarian berbasis `IME_ACTION_SEARCH` / tombol *Enter* untuk menyaring data secara *case-insensitive*.
* **Interaksi Pengguna:** Menampilkan notifikasi `Toast` saat pengguna memilih salah satu item negara maupun saat menjalankan pencarian.

![Tampilan Aplikasi List View](screenshots/listview.jpeg)

## Cara Menjalankan

1. Clone repositori ini ke komputer lokal.
2. Buka salah satu folder proyek (misalnya `inputnama_2354`) melalui Android Studio.
3. Tunggu proses Gradle *sync* selesai, lalu jalankan aplikasi pada emulator atau perangkat Android.
