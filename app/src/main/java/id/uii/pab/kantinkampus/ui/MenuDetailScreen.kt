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
import androidx.compose.ui.text.font.FontWeight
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
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("← Kembali")
        }
        Spacer(modifier = Modifier.height(8.dp))

        if (menu == null) {
            Text(text = "Menu tidak ditemukan")
        } else {
            Text(
                text = menu.name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = formatRupiah(menu.price),
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Kategori: ${menu.category}",
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Deskripsi",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = menu.description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
