package com.example.manulcollector.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.manulcollector.data.entity.ManulPostEntity

@Composable
fun ManulPostCard(
    post: ManulPostEntity,
    rating: Int,
    onOpenDetails: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    syncStatusLabel: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onOpenDetails
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = post.title,
                fontWeight = FontWeight.Bold
            )
            Text(text = syncStatusLabel)
            RatingStars(rating = rating)
            Text(
                text = post.description,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            if (post.imageUrl.isNotBlank()) {
                AsyncImage(
                    model = post.imageUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .padding(vertical = 8.dp),
                    contentScale = ContentScale.Crop
                )
            }
            Text(text = "Created: ${post.createdAt}")
            Row {
                TextButton(onClick = onEdit) {
                    Text(text = "Edit")
                }
                TextButton(onClick = onDelete) {
                    Text(text = "Delete")
                }
            }
        }
    }
}
