package id.uii.pab.kantinkampus.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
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

fun formatRupiah(price: Int): String {
    val formatter = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"))
    return "Rp ${formatter.format(price)}"
}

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
    onMenuClick: (Int) -> Unit,
    onRefresh: () -> Unit = {} // Gunakan jika mengerjakan Bonus (+10 poin)
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Daftar Menu",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            // Bagian Bonus (+10): Tombol Muat Ulang
            Button(
                onClick = onRefresh,
                enabled = !isLoading
            ) {
                Text("Muat Ulang")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(menus) { menu ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onMenuClick(menu.id) }
                            .padding(vertical = 12.dp)
                    ) {
                        Text(
                            text = menu.name,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = formatRupiah(menu.price),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}
