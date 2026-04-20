package ru.k.feature_chat.chats.chat.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import ru.k.core_ui.preview.ItindrPreview
import ru.k.core_ui.theme.BlackColor
import ru.k.core_ui.theme.GrayColor
import ru.k.core_ui.theme.ITindrTheme
import ru.k.feature_chat.R

@Composable
fun MessageInputBar(
    onSend: (String) -> Unit,
    onChooseImage: () -> Unit,
) {

    var text by remember { mutableStateOf("") }

    Row(
        modifier = Modifier
            .height(48.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        IconButton(
            onClick = onChooseImage,
            modifier = Modifier
                .size(48.dp)
                .clip(MaterialTheme.shapes.large)
                .border(BorderStroke(1.dp, GrayColor), MaterialTheme.shapes.large),
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = MaterialTheme.colorScheme.background,
                contentColor = GrayColor,
            ),
            shape = MaterialTheme.shapes.large,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_camera),
                contentDescription = "Choose image icon",
                modifier = Modifier.size(24.dp),
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.large)
                .background(MaterialTheme.colorScheme.surface),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            TextField(
                value = text,
                onValueChange = {
                    text = it
                },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(MaterialTheme.shapes.large)
                    .background(MaterialTheme.colorScheme.surface),
                shape = MaterialTheme.shapes.large,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    disabledContainerColor = MaterialTheme.colorScheme.surface,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                ),
                textStyle = MaterialTheme.typography.bodyMedium,
                placeholder = {
                    Text(
                        text = "Message...", // TODO("move to resources")
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            )
            IconButton(
                onClick = {

                },
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = MaterialTheme.colorScheme.onBackground,
                    contentColor = BlackColor,
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier,
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_plane),
                    contentDescription = "Send message icon",
                    modifier = Modifier.size(24.dp),
                )
            }
        }
    }
}

@ItindrPreview
@Composable
private fun MessageBarInputPreview() {
    ITindrTheme {
        MessageInputBar({}, {})
    }
}
