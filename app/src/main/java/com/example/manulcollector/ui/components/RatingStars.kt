package com.example.manulcollector.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun RatingStars(rating: Int) {
    val clamped = rating.coerceIn(1, 5)
    val activeColor = MaterialTheme.colorScheme.primary
    val inactiveColor = Color.Gray
    Row {
        for (i in 1..5) {
            val color = if (i <= clamped) activeColor else inactiveColor
            Text(text = "★", color = color)
        }
    }
}
