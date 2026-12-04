# Aplikasi Manajemen Data Mahasiswa

Aplikasi desktop berbasis Java GUI (Java Swing) untuk mengelola data mahasiswa (NIM, Nama, dan Jurusan) dengan penyimpanan sementara menggunakan `ArrayList` dan ekspor data ke file CSV.

## Identitas Mahasiswa
- **Nama:** [Damas Arya Wicaksana]
- **NIM:** [L0125128]
- **Kelas:** [C]

## Penjelasan Singkat Program
Program ini dibuat untuk memenuhi tugas praktikum mata kuliah PBO (Pemrograman Berorientasi Objek) dengan menerapkan konsep dasar OOP (pemisahan class model, pengelola data, antarmuka GUI, dan entry point), `ArrayList`, `JTable`, validasi input, *exception handling* (`try-catch`), manipulasi string (`.trim()`), serta penyimpanan file CSV tanpa menggunakan database maupun library eksternal.

## Daftar Fitur
- **Create (Tambah):** Menambahkan data mahasiswa baru (NIM, Nama, Jurusan) ke dalam daftar dan langsung menampilkannya di tabel.
- **Read (Tampil):** Menampilkan seluruh data mahasiswa dalam bentuk `JTable`.
- **Update (Ubah):** Memilih baris data di tabel, memuat nilainya ke form input, lalu memperbarui data setelah diedit.
- **Delete (Hapus):** Menghapus baris data mahasiswa yang dipilih dari daftar dan tabel.
- **Save CSV (Simpan CSV):** Menyimpan seluruh data mahasiswa yang ada ke file `data_mahasiswa.csv`.

## Screenshot GUI

### 1. Tampilan Utama & Input Data
[Tampilan Utama Aplikasi](image.png)

### 2. Data di Tabel & Notifikasi Simpan CSV
[Data di Tabel dan Notifikasi](image-1.png)
