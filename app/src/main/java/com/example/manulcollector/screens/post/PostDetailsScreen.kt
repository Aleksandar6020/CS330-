package com.example.manulcollector.screens.post

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.manulcollector.ui.components.ConfirmDialog
import com.example.manulcollector.ui.components.RatingStars
import com.example.manulcollector.viewmodel.PostDetailsViewModel

@Composable
fun PostDetailsScreen(
    postId: Int,
    onEdit: () -> Unit,
    onClose: () -> Unit
) {
    val vm: PostDetailsViewModel = hiltViewModel()
    val state by vm.state.collectAsState()
    var showDeleteConfirm by remember { mutableStateOf(false) }

    LaunchedEffect(postId) {
        if (postId != 0) {
            vm.load(postId)
        }
    }

    val post = state.post
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        if (post == null) {
            Text(text = "Post not found")
            return@Column
        }

        if (post.imageUrl.isNotBlank()) {
            AsyncImage(
                model = post.imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Crop
            )
        }
        Text(
            text = post.title,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 12.dp)
        )
        Text(
            text = if (post.syncStatus == "SYNCED") "Status: Synced" else "Status: Local",
            modifier = Modifier.padding(top = 4.dp)
        )
        RatingStars(
            rating = post.rating,
            onRatingChange = vm::updateRating
        )
        Text(
            text = post.description,
            modifier = Modifier.padding(top = 12.dp)
        )
        Text(
            text = "Created: ${post.createdAt}",
            modifier = Modifier.padding(top = 12.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(onClick = onClose) {
                Text(text = "Back")
            }
            Button(onClick = onEdit) {
                Text(text = "Edit")
            }
            OutlinedButton(onClick = { showDeleteConfirm = true }) {
                Text(text = "Delete")
            }
        }
    }

    if (showDeleteConfirm) {
        ConfirmDialog(
            title = "Delete post?",
            text = "Are you sure you want to delete this post?",
            onConfirm = {
                vm.delete()
                showDeleteConfirm = false
                onClose()
            },
            onDismiss = { showDeleteConfirm = false }
        )
    }
}
