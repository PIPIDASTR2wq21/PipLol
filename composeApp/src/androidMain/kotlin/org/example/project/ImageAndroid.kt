package org.example.project

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import coil3.compose.AsyncImage

@Composable
actual fun CoilAsyncImage(
    model: String,
    contentDescription: String?,
) {
    AsyncImage(
        model = model,
        contentDescription = contentDescription,
    )
}