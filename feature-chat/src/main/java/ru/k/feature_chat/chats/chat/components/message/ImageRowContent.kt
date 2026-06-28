@file:Suppress("MagicNumber", "PackageNaming", "PackageName")
package ru.k.feature_chat.chats.chat.components.message

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import kotlinx.datetime.LocalDateTime
import ru.k.core_ui.theme.BlackColor
import ru.k.core_ui.theme.WhiteColor
import ru.k.feature_chat.util.formatForMessage

@Composable
fun ImageRowContent(
    urls: List<String>,
    date: LocalDateTime,
    isOwnMessage: Boolean,
    onImageClick: () -> Unit,
) {
    if (urls.isEmpty()) return

    val r = 16.dp
    val shape = if (isOwnMessage) {
        RoundedCornerShape(r, r, 0.dp, r)
    } else {
        RoundedCornerShape(r, r, r, 0.dp)
    }

    val dateOrientation = if (isOwnMessage) Alignment.BottomEnd else Alignment.BottomStart
    val dateText = date.formatForMessage()

    val pagerState = rememberPagerState(pageCount = { urls.size })

    Box(
        modifier = Modifier
            .width(200.dp)
            .height(150.dp)
            .clip(shape),
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            AsyncImage(
                model = urls[page],
                contentDescription = "Message image $page",
                modifier = Modifier
                    .fillMaxSize()
                    .clickable { onImageClick() },
                contentScale = ContentScale.Crop,
            )
        }

        if (urls.size > 1) {
            Row(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(pagerState.pageCount) { iteration ->
                    val isActive = pagerState.currentPage == iteration
                    val color = if (isActive) WhiteColor else WhiteColor.copy(alpha = 0.5f)
                    val size = if (isActive) 8.dp else 6.dp

                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .clip(CircleShape)
                            .background(color)
                            .size(size)
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .padding(4.dp)
                .clip(CircleShape)
                .background(BlackColor.copy(0.5f), CircleShape)
                .align(dateOrientation),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = dateText,
                color = WhiteColor,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            )
        }
    }
}
