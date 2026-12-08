package id.uii.pab.kantinkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.uii.pab.kantinkampus.model.Menu

/**
 * Layar detail satu menu.
 *
 * @param menu menu yang dipilih, atau null jika tidak ditemukan
 * @param onBack dipanggil saat tombol kembali ditekan
 */
@Composable
fun MenuDetailScreen(
    menu: Menu?,
    onBack: () -> Unit
) {
    // TODO T1: Buat Column (fillMaxSize, padding 16.dp) berisi:
    //  - tombol kembali: TextButton(onClick = onBack) { Text("←") }
    //  - jika menu == null: Text("Menu tidak ditemukan")
    //  - jika tidak:
    //    - nama menu (gaya headlineSmall)
    //    - harga: formatRupiah(menu.price)
    //    - Text("Kategori: ...") berisi menu.category
    //    - Text("Deskripsi") dengan gaya titleMedium, lalu menu.description
    //  Semua teks harus diambil dari objek menu, bukan diketik langsung.
}
