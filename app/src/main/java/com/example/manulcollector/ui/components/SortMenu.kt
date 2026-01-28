package com.example.manulcollector.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.manulcollector.ui.state.SortMode

@Composable
fun SortMenu(
    selected: SortMode,
    onSelected: (SortMode) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val label = when (selected) {
        SortMode.NEWEST -> "Newest"
        SortMode.HIGHEST_RATED -> "Highest rated"
    }

    Box {
        TextButton(onClick = { expanded = true }) {
            Text(text = "Sort: $label")
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text = { Text(text = "Newest") },
                onClick = {
                    onSelected(SortMode.NEWEST)
                    expanded = false
                }
            )
            DropdownMenuItem(
                text = { Text(text = "Highest rated") },
                onClick = {
                    onSelected(SortMode.HIGHEST_RATED)
                    expanded = false
                }
            )
        }
    }
}
