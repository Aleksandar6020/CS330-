package com.example.manulcollector.screens.collection

import android.widget.Toast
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.manulcollector.data.entity.ManulPostEntity
import com.example.manulcollector.ui.components.ConfirmDialog
import com.example.manulcollector.ui.components.FilterChips
import com.example.manulcollector.ui.components.ManulPostCard
import com.example.manulcollector.ui.components.SearchBar
import com.example.manulcollector.ui.components.SortMenu
import com.example.manulcollector.viewmodel.CollectionViewModel
import kotlin.math.abs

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
    var deleteTarget by remember { mutableStateOf<ManulPostEntity?>(null) }
    val context = LocalContext.current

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
                    Button(onClick = { vm.addPost("Test", "Demo", selectedImageUri) }) {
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
                            rating = ratingFor(post),
                            onEdit = {
                                Toast.makeText(
                                    context,
                                    "Edit next step",
                                    Toast.LENGTH_SHORT
                                ).show()
                            },
                            onDelete = { deleteTarget = post }
                        )
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = {
                Toast.makeText(context, "Add/Edit next step", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(4.dp)
        ) {
            Text(text = "+")
        }
    }

    if (deleteTarget != null) {
        ConfirmDialog(
            title = "Удалить пост?",
            text = "Вы уверены, что хотите удалить этот пост?",
            onConfirm = {
                vm.deletePost(deleteTarget!!)
                deleteTarget = null
            },
            onDismiss = { deleteTarget = null }
        )
    }
}

private fun ratingFor(post: ManulPostEntity): Int {
    val base = if (post.id != 0) post.id else (post.createdAt % 1000).toInt()
    val normalized = abs(base)
    return (normalized % 5) + 1
}
