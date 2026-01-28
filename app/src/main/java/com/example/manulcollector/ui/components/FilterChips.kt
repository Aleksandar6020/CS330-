package com.example.manulcollector.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.manulcollector.ui.state.RatingFilter

@Composable
fun FilterChips(
    selected: RatingFilter,
    onSelected: (RatingFilter) -> Unit
) {
    val items = listOf(
        RatingFilter.ALL to "All",
        RatingFilter.FIVE to "5★",
        RatingFilter.FOUR_PLUS to "4★+",
        RatingFilter.THREE_PLUS to "3★+"
    )

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(vertical = 8.dp)
    ) {
        items(items) { (filter, label) ->
            FilterChip(
                selected = selected == filter,
                onClick = { onSelected(filter) },
                label = { Text(text = label) }
            )
        }
    }
}
