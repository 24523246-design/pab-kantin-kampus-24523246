package id.uii.pab.kantinkampus.data

import id.uii.pab.kantinkampus.model.Menu

// TODO T1: Isi daftar ini dengan minimal 5 menu buatan Anda sendiri.
//  - Gunakan data class Menu(id, name, price, category, description).
//  - id unik, dimulai dari 1.
//  - price dalam rupiah tanpa titik, misalnya 12000.
//  - category berisi "Makanan" atau "Minuman".
//  - description cukup satu kalimat.
//  Contoh format satu baris (jangan dipakai apa adanya):
//  Menu(1, "Nama Menu", 12000, "Makanan", "Deskripsi singkat menu."),
val dummyMenus: List<Menu> = listOf(
    Menu(1, "Nasi Goreng Kampung", 15000, "Makanan", "Nasi goreng bumbu tradisional dengan telur dadar dan acar."),
    Menu(2, "Soto Ayam Kuah Bening", 13000, "Makanan", "Soto ayam segar dengan suwiran daging ayam, soun, dan tauge."),
    Menu(3, "Es Jeruk Peras", 6000, "Minuman", "Perasan jeruk manis asli yang disajikan dingin dengan es batu."),
    Menu(4, "Bakso Urat Komplit", 16000, "Makanan", "Semangkuk bakso urat kenyal dengan mie kuning, tahu, dan kuah kaldu."),
    Menu(5, "Kopi Susu Gula Aren", 12000, "Minuman", "Kopi hitam yang dipadukan dengan susu segar dan gula aren.")

)
