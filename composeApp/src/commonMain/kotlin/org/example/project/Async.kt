package org.example.project

import androidx.compose.runtime.Composable

@Composable
expect fun CoilAsyncImage(
    model: String,
    contentDescription: String?,
)