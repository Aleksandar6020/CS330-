package com.example.manulcollector.screens.collection

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.manulcollector.viewmodel.CollectionViewModel

@Composable
fun CollectionScreen() {
    val vm: CollectionViewModel = hiltViewModel()
    val state by vm.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { vm.addDummyPost() }) {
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
                                Text(text = "Image: ${post.imageUrl}")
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
