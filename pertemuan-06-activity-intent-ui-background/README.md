# Pertemuan 6 - Activity, Intent, UI & Working in the Background

Mata kuliah: Programming Languages (Kelas 2A, Periode 2024/2025 Genap)  
Dosen pengajar: Elika Thea Kirana, S.T., M.Kom.  

Tugas: mengerjakan latihan Bab 1 (Guided 1–3), Bab 2 (Guided 1–4), modifikasi tampilan antarmuka, serta Challenge Bab 3 (modernisasi kode *deprecated*).

## Isi Repository

| Folder | Keterangan |
| :--- | :--- |
| `bab-1-activity-intent/guided-1-hello-world/` | Pengenalan struktur proyek Android & kustomisasi `ConstraintLayout` |
| `bab-1-activity-intent/guided-2-activity-intent/` | Navigasi dua arah antar halaman menggunakan *explicit* `Intent` |
| `bab-1-activity-intent/guided-3-intent-message/` | Pengiriman data pilihan `RadioButton` antar `Activity` dengan animasi *fade-in* |
| `bab-2-user-interface/guided-1-spinner-listview/` | Implementasi komponen `Spinner` dan `ListView` berbasis `ArrayAdapter` |
| `bab-2-user-interface/guided-2-datepicker/` | Pemilihan tanggal melalui `DatePickerDialog` dan pengiriman data ke `Activity` kedua |
| `bab-2-user-interface/guided-3-menu-dialog/` | Interaksi dialog konfirmasi (`AlertDialog`), *custom dialog* input, dan simulasi *loading* |
| `bab-2-user-interface/guided-4-layout/` | Implementasi menu pilihan minuman pada `ActionBar` (*Options Menu*) |
| `bab-3-challenge-background/` | Challenge perbaikan dan pembaruan kode *background* / *deprecated* |
| `screenshots/` | Kumpulan screenshot hasil aplikasi & kode per latihan |
| `laporan/LAP06_2354.pdf` | Laporan lengkap praktikum |

---

## Rincian Latihan & Modifikasi

### Bab 1 — Activity & Intent

#### 1. Guided 1: Hello World (`guided-1-hello-world`)
* **Struktur & Layout:** Menggunakan `ConstraintLayout` sebagai *root layout* dengan latar belakang gambar langit berbintang (`@drawable/starry_sky`) dan dukungan *edge-to-edge* window insets.
* **Kustomisasi Teks:** Menampilkan `TextView` `"Hello Galaxy!"` dengan *font* kustom `Montserrat Bold`, ukuran `28sp`, serta efek bayangan (`shadowColor`, `shadowDx`, `shadowDy`, `shadowRadius`) di bagian bawah layar.

![Hello World](screenshots/bab1-guided1-hello-world.jpeg)

#### 2. Guided 2: Activity & Intent (`guided-2-activity-intent`)
* **Navigasi Dua Arah:** Menghubungkan `MainActivity` dan `ActivityIntent2` menggunakan *explicit* `Intent` melalui tombol `NEXT ACTIVITY` dan `BACK TO MAIN`.
* **Modifikasi UI:** Menerapkan tema warna ungu pastel (`#F3E5F5` dan `#EDE7F6`), `LinearLayout` terpusat (*center gravity*), serta tombol membulat (`@drawable/rounded_button`) dengan efek `elevation="8dp"`.

![Activity Intent](screenshots/bab1-guided2-activity-intent.jpeg)

#### 3. Guided 3: Intent Message (`guided-3-intent-message`)
* **Pengiriman Data (`putExtra`):** Mengambil nilai warna yang dipilih pengguna dari `RadioGroup` (`Merah`, `Hijau`, `Biru`) dan mengirimkannya ke `DisplayMessage` menggunakan konstanta `EXTRA_MESSAGE`.
* **Tampilan Dinamis & Animasi:** Halaman tujuan menyesuaikan emoji (❤️, 🍀, 💧) dan warna teks berdasarkan pilihan pengguna, dilengkapi tombol `KEMBALI` dinamis serta transisi animasi `fade_in` (`<alpha>` berdurasi `1000ms`).

![Intent Message](screenshots/bab1-guided3-intent-message.jpeg)

---

### Bab 2 — User Interface

#### 1. Guided 1: Spinner & ListView (`guided-1-spinner-listview`)
* **Menu Pilihan (`Spinner`):** Menampilkan dropdown pilihan bahan masakan (*Parsley*, *Olive Oil*, *Spaghetti*, *Fried Garlic*) dengan notifikasi `Toast` otomatis saat item dipilih.
* **Daftar Vertikal (`ListView`):** Menyediakan tombol `LIHAT DAFTAR BAHAN` untuk berpindah ke `ListViewActivity` yang menampilkan seluruh daftar bahan menggunakan `ArrayAdapter` dan tombol `KEMBALI`.

![Spinner ListView](screenshots/bab2-guided1-spinner-listview.jpeg)

#### 2. Guided 2: DatePicker (`guided-2-datepicker`)
* **Dialog Kalender (`DatePickerDialog`):** Membuka pemilih tanggal berbasis `Calendar` saat kolom `EditText` disentuh (`MotionEvent.ACTION_UP`), lalu memformat hasil pilihan menjadi `DD/MM/YYYY`.
* **Tampilan Hasil:** Mengirim string tanggal yang dipilih ke `Activity2` dan menampilkannya menggunakan *string formatting* (`Tanggal lahir Anda: %1$s`).

![DatePicker](screenshots/bab2-guided2-datepicker.jpeg)

#### 3. Guided 3: Menu & Dialog (`guided-3-menu-dialog`)
* **Dialog Konfirmasi & Input Kustom:** Menyediakan tiga pilihan menu (*Bebek Peking*, *Janji Jiwa Coffee*, *Martabak Nutella*) yang memicu `AlertDialog` konfirmasi (*Yes/No/Cancel*), dialog input teks kustom untuk menu *Janji Jiwa Coffee*, serta dialog simulasi proses *Loading*.
* **Pembaruan Status:** Menampilkan hasil akhir menu yang dipilih pada kolom teks utama di layar awal.

![Menu Dialog 1](screenshots/bab2-guided3-menu-dialog-1.jpeg)
![Menu Dialog 2](screenshots/bab2-guided3-menu-dialog-2.jpeg)
![Menu Dialog 3](screenshots/bab2-guided3-menu-dialog-3.jpeg)

#### 4. Guided 4: ActionBar Menu (`guided-4-layout`)
* **Options Menu (`menu_main.xml`):** Menampilkan daftar pilihan minuman lengkap dengan ikon emoji (*Softdrink*, *Coffee*, *Milk*, *Tea*, *Syrup*, *Milkshake*, *Fruity Juice*) serta item overflow `Lainnya` di bilah atas aplikasi.
* **Respons Interaksi:** Memperbarui teks status di tengah layar menjadi `"You chose [Minuman]"` saat item menu dipilih, atau memunculkan `Toast` saat menu `Lainnya` ditekan.

![Layout 1](screenshots/bab2-guided4-layout-1.jpeg)
![Layout 2](screenshots/bab2-guided4-layout-2.jpeg)


---

## Cara Menjalankan

1. Clone repository ini ke komputer lokal.
2. Buka salah satu folder proyek (misalnya `bab-2-user-interface/guided-1-spinner-listview`) di Android Studio.
3. Tunggu proses Gradle *sync* selesai, lalu jalankan aplikasi pada emulator atau perangkat Android.
