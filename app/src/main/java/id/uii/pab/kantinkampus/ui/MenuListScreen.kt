package id.uii.pab.kantinkampus.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.uii.pab.kantinkampus.model.Menu
import java.text.NumberFormat
import java.util.Locale

/**
 * Layar daftar menu.
 *
 * @param menus daftar menu yang ditampilkan
 * @param isLoading true selama data sedang dimuat
 * @param onMenuClick dipanggil dengan id menu saat sebuah baris ditekan
 */
@Composable
fun MenuListScreen(
    menus: List<Menu>,
    isLoading: Boolean,
    onMenuClick: (Int) -> Unit
) {
    // TODO T1: Buat Column (fillMaxSize, padding 16.dp) berisi:
    //  - Text("Daftar Menu") dengan gaya MaterialTheme.typography.headlineSmall
    //  - LazyColumn yang menampilkan setiap menu:
    //      * nama menu (fontWeight = FontWeight.Bold)
    //      * harga di bawahnya: formatRupiah(menu.price), gaya bodySmall
    //      * baris dapat ditekan: Modifier.clickable { onMenuClick(menu.id) }
    //      * HorizontalDivider() di bawah setiap baris
    // TODO T2: Jika isLoading bernilai true, tampilkan CircularProgressIndicator()
    //  di tengah layar sebagai pengganti LazyColumn.
    //  Gunakan Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center).
}

// Sudah jadi, jangan diubah. Contoh: formatRupiah(15000) menghasilkan "Rp15.000".
fun formatRupiah(price: Int): String =
    "Rp" + NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID")).format(price)
