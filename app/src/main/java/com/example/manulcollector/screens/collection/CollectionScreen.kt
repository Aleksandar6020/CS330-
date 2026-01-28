package com.example.manulcollector.screens.collection

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.manulcollector.viewmodel.CollectionViewModel

@Composable
fun CollectionScreen() {
    val vm: CollectionViewModel = hiltViewModel()
    val state by vm.state.collectAsState()
    var selectedImageUri by rememberSaveable { mutableStateOf("") }
    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        selectedImageUri = uri?.toString().orEmpty()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { imagePicker.launch("image/*") }) {
                Text(text = "Pick image")
            }
            Button(onClick = { vm.addPost("Test", "Demo", selectedImageUri) }) {
                Text(text = "Add test post")
            }
        }

        if (state.posts.isEmpty()) {
            Text(text = "No posts yet")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(state.posts) { post ->
                    Card(modifier = Modifier.padding(horizontal = 4.dp)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = post.title,
                                fontWeight = FontWeight.Bold
                            )
                            Text(text = post.description)
                            if (post.imageUrl.isNotEmpty()) {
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
                            TextButton(onClick = { vm.deletePost(post) }) {
                                Text(text = "Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}
