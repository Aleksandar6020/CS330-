package com.example.manulcollector.screens.post

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.manulcollector.ui.components.ConfirmDialog
import com.example.manulcollector.viewmodel.PostEditorViewModel

@Composable
fun PostEditorScreen(
    postId: Int? = null,
    onClose: () -> Unit
) {
    val vm: PostEditorViewModel = hiltViewModel()
    val state by vm.state.collectAsState()
    var showDeleteConfirm by remember { mutableStateOf(false) }

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        vm.setImageUri(uri?.toString().orEmpty())
    }

    LaunchedEffect(postId) {
        if (postId != null && postId != 0) {
            vm.load(postId)
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = if (state.isEdit) "Edit post" else "Add post")
        OutlinedTextField(
            value = state.title,
            onValueChange = vm::setTitle,
            label = { Text(text = "Title") },
            isError = state.titleError != null,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            singleLine = true
        )
        if (state.titleError != null) {
            Text(
                text = state.titleError ?: "",
                modifier = Modifier.padding(top = 4.dp)
            )
        }
        OutlinedTextField(
            value = state.description,
            onValueChange = vm::setDescription,
            label = { Text(text = "Description") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            maxLines = 4
        )
        OutlinedTextField(
            value = state.imageUri,
            onValueChange = vm::setImageUri,
            label = { Text(text = "Image URL") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            singleLine = true
        )
        Text(
            text = "Rating",
            modifier = Modifier.padding(top = 12.dp)
        )
        Row(
            modifier = Modifier.padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            for (i in 1..5) {
                val star = if (i <= state.rating) "★" else "☆"
                Text(
                    text = star,
                    modifier = Modifier
                        .clickable { vm.setRating(i) }
                        .padding(2.dp),
                    maxLines = 1,
                    overflow = TextOverflow.Clip
                )
            }
        }
        if (state.imageUri.isNotBlank()) {
            AsyncImage(
                model = state.imageUri,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .padding(top = 12.dp),
                contentScale = ContentScale.Crop
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { if (vm.save()) onClose() }) {
                Text(text = "Save")
            }
            TextButton(onClick = onClose) {
                Text(text = "Cancel")
            }
            if (state.isEdit) {
                TextButton(onClick = { showDeleteConfirm = true }) {
                    Text(text = "Delete")
                }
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
