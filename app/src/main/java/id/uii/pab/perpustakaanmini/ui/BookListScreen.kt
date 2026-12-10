package id.uii.pab.perpustakaanmini.ui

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
import id.uii.pab.perpustakaanmini.model.Book

/**
 * Layar daftar book.
 *
 * @param books daftar book yang ditampilkan
 * @param isLoading true selama data sedang dimuat
 * @param onBookClick dipanggil dengan id book saat sebuah baris ditekan
 * @param onReloadClick dipanggil saat tombol "Muat Ulang" ditekan
 */
@Composable
fun BookListScreen(
    books: List<Book>,
    isLoading: Boolean,
    onBookClick: (Int) -> Unit,
    onReloadClick: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Daftar Buku", style = MaterialTheme.typography.headlineSmall)
            Button(
                onClick = onReloadClick,
                enabled = !isLoading
            ) {
                Text("Muat Ulang")
            }
        }
        Spacer(Modifier.height(8.dp))
        if (isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn {
                items(books) { book ->
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .clickable { onBookClick(book.id) }
                            .padding(vertical = 8.dp)
                    ) {
                        Text(book.title, fontWeight = FontWeight.Bold)
                        Text(book.author, style = MaterialTheme.typography.bodySmall)
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}