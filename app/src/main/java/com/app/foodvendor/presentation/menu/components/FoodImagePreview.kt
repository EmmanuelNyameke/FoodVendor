package com.app.foodvendor.presentation.menu.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

/**
 * Displays the selected food image.
 */
@Composable
fun FoodImagePreview(
    imageUrl: String,
    onRemoveImage: () -> Unit
) {

    if (imageUrl.isNotBlank()) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 10f)
                .clip(
                    RoundedCornerShape(18.dp)
                )
        ) {

            AsyncImage(
                model = imageUrl,
                contentDescription =
                    "Food image preview",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            IconButton(
                onClick = onRemoveImage,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .background(
                        color =
                            MaterialTheme.colorScheme
                                .surface.copy(alpha = 0.9f),
                        shape =
                            RoundedCornerShape(50)
                    )
            ) {

                Icon(
                    imageVector =
                        Icons.Default.Delete,
                    contentDescription =
                        "Remove image"
                )
            }
        }

    } else {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 10f)
                .clip(
                    RoundedCornerShape(18.dp)
                )
                .background(
                    MaterialTheme.colorScheme
                        .surfaceVariant
                ),
            contentAlignment =
                Alignment.Center
        ) {

            Column(
                horizontalAlignment =
                    Alignment.CenterHorizontally,
                verticalArrangement =
                    Arrangement.spacedBy(8.dp)
            ) {

                Icon(
                    imageVector =
                        Icons.Default.AddPhotoAlternate,
                    contentDescription = null
                )

                Text(
                    text = "Add a food image",
                    style =
                        MaterialTheme.typography.bodyMedium
                )

                Text(
                    text =
                        "A good image helps customers recognize the item.",
                    style =
                        MaterialTheme.typography.bodySmall,
                    color =
                        MaterialTheme.colorScheme
                            .onSurfaceVariant
                )
            }
        }
    }
}