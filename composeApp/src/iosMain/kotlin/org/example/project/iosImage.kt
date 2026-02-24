package org.example.project


import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import platform.Foundation.NSData
import platform.Foundation.NSURL
import platform.Foundation.NSURLSession
import platform.UIKit.UIImage
import platform.UIKit.UIImageView
import platform.UIKit.UIViewContentMode
import androidx.compose.runtime.*  // для LaunchedEffect, remember, mutableStateOf
import kotlinx.coroutines.*        // для корутин
import kotlinx.cinterop.*          // для ExperimentalForeignApi
import platform.Foundation.*        // для NSURL, NSData и т.д.
import platform.UIKit.*

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun CoilAsyncImage(
    model: String,
    contentDescription: String?,
) {
    var image by remember { mutableStateOf<UIImage?>(null) }

    LaunchedEffect(model) {
        // Простая загрузка без обработки ошибок
        val nsUrl = NSURL.URLWithString(model)
        val data = nsUrl?.let { NSData.dataWithContentsOfURL(it) }
        image = data?.let { UIImage.imageWithData(it) }
    }

    UIKitView(
        factory = {
            UIImageView().apply {
                contentMode = UIViewContentMode.UIViewContentModeScaleAspectFit
            }
        },
        update = { imageView ->
            imageView.image = image
        }
    )
}

