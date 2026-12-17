# Pertemuan 14 - Hardware (Sensor & Kamera)

Mata kuliah: Programming Languages (Kelas 2A, Periode 2024/2025 Genap)  
Dosen pengajar: Elika Thea Kirana, S.T., M.Kom.  

Tugas: mengerjakan proyek Guided materi Hardware (sensor Proximity, sensor Accelerometer, dan Camera) serta membuat laporan.

## Isi Repository

| Folder / File | Keterangan |
| :--- | :--- |
| `camera_2354/` | Aplikasi Camera berbasis CameraX (`com.example.camera_2354`) |
| `proximity_2354/` | Aplikasi Sensor Proximity (`com.example.proximity_2354`) |
| `accelerometer_2354/` | Aplikasi Sensor Accelerometer (`com.example.accelerometer_2354`) |
| `laporan/LAP14_2354.pdf` | Laporan lengkap praktikum |

---

## Ringkasan Proyek & Modifikasi

### 1. Aplikasi Camera (`camera_2354`)
* **Preview & Pengambilan Foto:** Menggunakan CameraX (`PreviewView`, `ImageCapture`, `CameraSelector`) yang diikat ke *lifecycle* activity untuk menampilkan *live preview* kamera belakang, mengambil foto melalui tombol **Ambil Foto**, menyimpan hasil ke penyimpanan perangkat, serta menampilkan notifikasi `Toast`.
* **Izin & Tema:** Menangani *runtime permission* kamera (`CAMERA`) serta memakai tema kustom bernuansa ungu *soft* dengan `Toolbar` manual dan tombol membulat.

<p align="center">
  <img src="screenshots/camera-2354.png" width="240" alt="Aplikasi Camera 2354" />
</p>

### 2. Aplikasi Sensor Proximity (`proximity_2354`)
* **Deteksi Jarak Objek:** Memanfaatkan `SensorManager`, `Sensor.TYPE_PROXIMITY`, dan `SensorEventListener` di `MainActivity` untuk memantau perubahan jarak (`event.values[0]`) dan memperbarui status tampilan secara *real-time*.
* **Tampilan & Tema:** Menampilkan status deteksi objek di tengah layar dengan tema kustom ungu *soft* (`purple_primary`, `purple_dark`, `white`).

<p align="center">
  <img src="screenshots/proximity-2354.png" width="420" alt="Aplikasi Proximity 2354" />
</p>

### 3. Aplikasi Sensor Accelerometer (`accelerometer_2354`)
* **Pembacaan Sumbu & Status Gerak:** Menggunakan `SensorManager`, `Sensor.TYPE_ACCELEROMETER`, dan `SensorEventListener` untuk menampilkan nilai sumbu **X**, **Y**, dan **Z** secara *real-time* serta menghitung delta perubahan untuk menentukan status **Diam** atau **Digerakkan** (menggantikan pendekatan *toast* guncangan agar lebih stabil terhadap *noise*/gravitasi).
* **Tampilan & Tema:** Menata nilai sumbu dan status secara vertikal di tengah layar dengan nuansa ungu *soft* yang seragam dengan modul lainnya.

<p align="center">
  <img src="screenshots/accelerometer-2354.png" width="420" alt="Aplikasi Accelerometer 2354" />
</p>

---

## Cara Menjalankan

1. *Clone* repositori ini ke komputer lokal.
2. Buka proyek Android Studio (atau buat proyek baru) pada modul yang diinginkan (`camera_2354/`, `proximity_2354/`, atau `accelerometer_2354/`) dan salin isi `main/` ke `app/src/main/`.
3. Tunggu proses *Gradle sync* selesai, lalu jalankan aplikasi pada perangkat Android fisik agar sensor *proximity*, *accelerometer*, dan kamera dapat diuji secara optimal.
