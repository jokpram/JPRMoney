# JPRMoney - Aplikasi Pencatat Keuangan Pribadi

![Platform](https://img.shields.io/badge/Platform-Android-brightgreen)
![Language](https://img.shields.io/badge/Language-Kotlin-blue)
![UI Toolkit](https://img.shields.io/badge/UI-Jetpack%20Compose-purple)
![Min SDK](https://img.shields.io/badge/Min%20SDK-29-orange)

**JPRMoney** adalah aplikasi Android modern untuk membantu Anda mengelola keuangan pribadi dengan mudah dan intuitif. Dibangun sepenuhnya dengan **Kotlin** dan **Jetpack Compose**, aplikasi ini memungkinkan Anda mencatat pemasukan dan pengeluaran, mengelola kategori, serta memantau kesehatan finansial Anda langsung dari perangkat Android.

---

## ✨ Fitur Utama

- **Catat Transaksi**: Tambahkan, lihat, edit, dan hapus transaksi pemasukan atau pengeluaran Anda dengan cepat.
- **Manajemen Kategori**: Kelola kategori untuk mengelompokkan setiap transaksi (misal: Makanan, Transportasi, Gaji).
- **Ringkasan Keuangan**: Lihat ringkasan saldo, total pemasukan, dan total pengeluaran di beranda.
- **Daftar Transaksi**: Telusuri semua riwayat transaksi dalam satu daftar yang terorganisir.
- **Antarmuka Modern**: Dibangun dengan Material Design 3 (Material You), memberikan tampilan yang bersih, responsif, dan nyaman digunakan.
- **Penyimpanan Lokal**: Semua data disimpan secara lokal di perangkat menggunakan database Room, memastikan privasi Anda tetap terjaga.

---

## 🛠️ Teknologi yang Digunakan

Proyek ini dibangun dengan teknologi modern dan praktik terbaik pengembangan Android:

- **Bahasa Pemrograman**: 100% [Kotlin](https://kotlinlang.org/)
- **UI Toolkit**: [Jetpack Compose](https://developer.android.com/jetpack/compose) untuk deklaratif UI.
- **Arsitektur**: Mengikuti prinsip **MVVM (Model-View-ViewModel)**.
- **Navigasi**: [Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
- **Database Lokal**: [Room Database](https://developer.android.com/training/data-storage/room)
- **Dependency Injection**: Dependency injection manual dengan Container (dapat di-upgrade ke Dagger/Hilt).
- **Material Design**: [Material 3](https://m3.material.io/)

---

---

## 🏗️ Arsitektur Proyek

Proyek ini memiliki struktur paket yang rapi dan terorganisir untuk memisahkan tanggung jawab (separation of concerns):

```text
com.joko.financeapp/
├── data/                # Lapisan data: Database, DAO, Entity, Repository
├── di/                  # Dependency Injection (AppContainer)
├── ui/
│   ├── components/      # Komponen UI yang dapat digunakan kembali (Composable)
│   ├── navigation/      # Konfigurasi navigasi aplikasi (NavGraph)
│   ├── screens/         # Layar-layar utama aplikasi (Home, Transactions, dll.)
│   └── theme/           # Tema, warna, tipografi, dan bentuk Material 3
├── viewmodel/           # ViewModel yang menjembatani UI dan data
└── MainActivity.kt      # Titik masuk utama aplikasi
