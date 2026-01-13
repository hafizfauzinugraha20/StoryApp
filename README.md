
# 📚 StoryApp (Buku Cerita)

**StoryApp** adalah aplikasi Android berbasis Java yang menyajikan kumpulan cerita rakyat Indonesia yang populer. Aplikasi ini dirancang untuk memberikan pengalaman membaca yang menyenangkan bagi pengguna melalui antarmuka yang sederhana dan interaktif.

## ✨ Fitur Utama

* **Daftar Cerita Rakyat**: Menampilkan berbagai cerita rakyat terkenal seperti Bawang Merah Bawang Putih, Kancil, Malin Kundang, dan Timun Mas.
* **Antarmuka RecyclerView**: Menggunakan `RecyclerView` untuk menampilkan daftar cerita secara efisien dengan gambar dan deskripsi singkat.
* **Detail Cerita**: Halaman khusus untuk membaca isi cerita secara lengkap beserta gambar ilustrasinya.
* **Navigasi Seamless**: Perpindahan antar halaman yang mulus menggunakan `Intent` untuk mengirim data objek cerita.
* **Desain Responsif**: Tampilan yang dioptimalkan untuk berbagai ukuran layar perangkat Android.

## 🛠️ Teknologi & Library

* **Bahasa Pemrograman**: Java.
* **UI Framework**: Android Material Design Components.
* **Data Handling**: Objek Model `Story` yang mengimplementasikan `Serializable` untuk pengiriman data antar aktivitas.

## 📂 Struktur Proyek Penting

* `MainActivity.java`: Mengelola inisialisasi daftar cerita dan pengaturan adapter.
* `StoryDetailActivity.java`: Menampilkan detail lengkap dari cerita yang dipilih pengguna.
* `StoryAdapter.java`: Penghubung data cerita dengan tampilan `RecyclerView`.
* `Story.java`: Kelas model data untuk menampung informasi judul, deskripsi, isi cerita, dan gambar.

---

## 📸 Panduan Screenshot

Untuk dokumentasi yang menarik, Anda disarankan mengambil screenshot pada bagian-bagian berikut:

| **1. Beranda (Home)** | **2. Detail Cerita** |
| --- | --- |
|  |  |
| Menampilkan daftar cerita rakyat dengan gambar ikonik. | Menampilkan teks cerita lengkap dan gambar ilustrasi besar. |

---

## 🚀 Cara Menjalankan

1. *Clone* atau unduh repositori ini.
2. Buka proyek menggunakan **Android Studio**.
3. Pastikan konfigurasi SDK sesuai (Minimal API 26).
4. Jalankan aplikasi pada Emulator atau perangkat fisik Android.

## 📝 Lisensi

Proyek ini dikembangkan oleh **Hafiz Fauzi Nugraha** untuk tujuan edukasi dan pelestarian cerita rakyat melalui platform digital.
