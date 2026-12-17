# Pertemuan 9 - SQLite Database

Mata kuliah: Programming Languages (Kelas 2A, Periode 2024/2025 Genap)  
Dosen pengajar: Elika Thea Kirana, S.T., M.Kom.  

Tugas: mengerjakan praktik Pembuatan Database SQLite dengan Editor, Pembuatan Database SQLite dengan Program, serta Tugas Guided 1 - SQLite dan membuat laporannya.

## Isi Repository

| Folder | Keterangan |
| :--- | :--- |
| `praktik-1-sqlite-editor/` | Praktik 1 - Pembuatan Database SQLite dengan Editor (`com.example.mylibrary`) |
| `praktik-2-sqlite-program/` | Praktik 2 - Pembuatan Database SQLite dengan Program (`com.example.latihandatabase_2354`) |
| `tugas-guided-1-sqlite/` | Tugas Guided 1 - Aplikasi SQLite (`com.example.aplikasisqlite`) |
| `laporan/LAP09_2354.pdf` | Laporan lengkap praktikum |

---

## Rincian Praktik & Tugas

### 1. Praktik 1 — Pembuatan Database SQLite dengan Editor (`praktik-1-sqlite-editor`)
* **Pengelolaan Database Visual:** Menggunakan DB Browser for SQLite untuk membuat basis data lokal (`BUKUDB.db`) beserta tabel `BUKU` (`id` integer primary key autoincrement, `title`, `isbn`, `publisher`), serta melakukan operasi *insert*, *browse*, *edit*, dan *delete* record.

### 2. Praktik 2 — Pembuatan Database SQLite dengan Program (`praktik-2-sqlite-program`)
* **Database Helper (`DatabaseHelper`):** Mengelola basis data `student_database` versi `1` dan tabel `students` (`id`, `name`) melalui `SQLiteOpenHelper` dengan method `addStudentDetail(String student)` dan `getAllStudentsList()`.
* **Alur & Modifikasi UI:** Menyediakan kolom input nama (`etName`), tombol `Store Data` (dengan validasi input kosong dan notifikasi `Toast` `"Stored Successfully!"` atau `"Please enter a name"`), serta tombol `Get Data` untuk menampilkan daftar nama tersimpan pada `TextView` (`tvNames`). Tampilan ditata rata tengah dengan nuansa ungu pastel (`#F3E5F5` dan `#E1BEE7`) serta sudut input membulat (`@drawable/rounded_edittext`).

![Praktik 2 SQLite Program](screenshots/praktik-2-sqlite-program.png)

### 3. Tugas Guided 1 — Aplikasi SQLite (`tugas-guided-1-sqlite`)
* **Arsitektur Package:** Disusun ke dalam paket `model` (`User.java`), `control` (`AndroidOpenDbHelper.java` untuk basis data `UserDatabase.db` dan tabel `user` dengan kolom `username` & `password`), serta `main` (`ShowActivity`, `InsertActivity`, dan `UpdateAndDelete`).
* **Operasi CRUD & Modifikasi UI:** Mendukung penambahan data baru (`InsertActivity` dengan tombol `Save` dan `Cancel`), penampilan daftar pengguna pada `ListView` (`ShowActivity` dengan pembaruan otomatis di `onResume()`), serta pengubahan atau penghapusan data saat item diklik (`UpdateAndDelete` dengan tombol `Update`, `Delete`, dan `Cancel`), dibalut tema ungu lembut dan tata letak terpusat.

![Tugas Guided 1 SQLite](screenshots/tugas-guided-1-sqlite.png)

*(Catatan: pastikan nama file pada `screenshots/...png` sesuai dengan nama file gambar yang kamu unggah ke folder `screenshots/`.)*

---

## Cara Menjalankan

1. Clone repository ini ke komputer lokal.
2. Buka salah satu folder proyek (misalnya `tugas-guided-1-sqlite`) di Android Studio.
3. Tunggu proses Gradle *sync* selesai, lalu jalankan aplikasi pada emulator atau perangkat Android.
