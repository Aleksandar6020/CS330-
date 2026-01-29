package com.example.manulcollector.screens.collection

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.manulcollector.data.entity.ManulPostEntity
import com.example.manulcollector.navigation.Routes
import com.example.manulcollector.ui.components.ConfirmDialog
import com.example.manulcollector.ui.components.FilterChips
import com.example.manulcollector.ui.components.ManulPostCard
import com.example.manulcollector.ui.components.SearchBar
import com.example.manulcollector.ui.components.SortMenu
import com.example.manulcollector.viewmodel.CollectionViewModel

@Composable
fun CollectionScreen(navController: NavHostController) {
    val vm: CollectionViewModel = hiltViewModel()
    val state by vm.state.collectAsState()
    var selectedImageUri by rememberSaveable { mutableStateOf("") }
    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        selectedImageUri = uri?.toString().orEmpty()
    }
    var deleteTarget by remember { mutableStateOf<ManulPostEntity?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            SearchBar(
                query = state.query,
                onQueryChange = vm::onQueryChange
            )
            FilterChips(
                selected = state.filter,
                onSelected = vm::onFilterChange
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SortMenu(
                    selected = state.sort,
                    onSelected = vm::onSortChange
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { imagePicker.launch("image/*") }) {
                        Text(text = "Pick image")
                    }
                    Button(onClick = { vm.addPost("Test", "Demo", selectedImageUri, 3) }) {
                        Text(text = "Add test post")
                    }
                }
            }

            if (state.items.isEmpty()) {
                Text(text = "No posts yet")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(state.items) { post ->
                        ManulPostCard(
                            post = post,
                            rating = post.rating,
                            onOpenDetails = {
                                navController.navigate("post/details/${post.id}")
                            },
                            onEdit = { navController.navigate("post/edit/${post.id}") },
                            onDelete = { deleteTarget = post },
                            syncStatusLabel = if (post.syncStatus == "SYNCED") "Synced" else "Local"
                        )
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = { navController.navigate(Routes.POST_ADD) },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(4.dp)
        ) {
            Text(text = "+")
        }
    }

    if (deleteTarget != null) {
        ConfirmDialog(
            title = "Delete post?",
            text = "Are you sure you want to delete this post?",
            onConfirm = {
                vm.deletePost(deleteTarget!!)
                deleteTarget = null
            },
            onDismiss = { deleteTarget = null }
        )
    }
}
