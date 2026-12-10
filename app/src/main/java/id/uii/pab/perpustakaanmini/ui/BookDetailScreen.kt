package id.uii.pab.perpustakaanmini.ui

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
import id.uii.pab.perpustakaanmini.model.Book

/**
 * Layar detail satu book.
 *
 * @param book book yang dipilih, atau null jika tidak ditemukan
 * @param onBack dipanggil saat tombol kembali ditekan
 */
@Composable
fun BookDetailScreen(
    book: Book?,
    onBack: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        TextButton(onClick = onBack) { Text("←") }
        if (book == null) {
            Text("Buku tidak ditemukan")
        } else {
            Text(book.title, style = MaterialTheme.typography.headlineSmall)
            Text(book.author)
            Spacer(Modifier.height(16.dp))
            Text("Tahun terbit: ${book.year}")
            Spacer(Modifier.height(16.dp))
            Text("Sinopsis", style = MaterialTheme.typography.titleMedium)
            Text(book.synopsis)
        }
    }
}