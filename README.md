# Latihan PAB — Kantin Kampus (Starter)

> **Repository ini untuk LATIHAN**, bukan untuk kuis yang dinilai. Gunakan untuk
> berlatih format dan alur pengerjaan kuis sebelum kuis sebenarnya.

Proyek starter untuk latihan Pengembangan Aplikasi Bergerak (SIF502), studi kasus
**Kantin Kampus**. Baca naskah soal latihan sebelum mulai:
[Naskah-Soal-Kantin-Kampus.pdf](Naskah-Soal-Kantin-Kampus.pdf).

> Saat mengumpulkan, ganti seluruh isi README ini dengan jawaban yang diminta
> pada Bagian I naskah soal (maksimal 3 baris).

## Cara mengambil proyek

1. Tekan tombol **Use this template → Create a new repository** di kanan atas halaman ini.
2. Beri nama `pab-kantin-kampus-NIM` (ganti NIM dengan NIM Anda) dan pilih **Public**.
3. Clone repository milik Anda:

   ```bash
   git clone https://github.com/USERNAME/pab-kantin-kampus-NIM.git
   ```

4. Buka folder hasil clone di Android Studio, tunggu Gradle sync selesai, lalu jalankan.
   Layar masih kosong. Itu normal.
5. Buka **View → Tool Windows → TODO** untuk melihat semua bagian yang harus dikerjakan.

## Isi proyek

```
app/src/main/java/id/uii/pab/kantinkampus/
├── MainActivity.kt                ← ada TODO (T1, T2)
├── model/Menu.kt                  ← SUDAH JADI, jangan diubah
├── data/MenuData.kt               ← ada TODO (T1)
├── data/MenuRepository.kt         ← ada TODO (T3)
├── ui/MenuViewModel.kt            ← ada TODO (T2, T3)
├── ui/MenuListScreen.kt           ← ada TODO (T1, T2)
├── ui/MenuDetailScreen.kt         ← ada TODO (T1)
└── ui/theme/                      ← SUDAH JADI
```

## Aturan singkat

- Tulis kode hanya di bagian bertanda `// TODO`.
- Jangan mengubah `build.gradle.kts`, menambah library, atau menambah dependency.
- Aplikasi harus berjalan tanpa internet.
- Commit dan push ke repository Anda sebelum waktu latihan berakhir.

## Yang Telah Dilakukan

Layar yang dibuat: Layar Daftar Menu (MenuListScreen) dan Layar Detail Menu (MenuDetailScreen).
UI: MainActivity.kt, MenuListScreen.kt, MenuDetailScreen.kt | ViewModel: MenuViewModel.kt | Repository: MenuRepository.kt, MenuData.kt.
