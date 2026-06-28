@file:Suppress("MagicNumber")
package k.itindr.features.match.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import ru.k.core_navigation.navigation.PersonUio
import ru.k.core_ui.theme.WhiteColor
import ru.k.feature_chat.R

@Composable
internal fun MatchPersonsComponent(
    currentUser: PersonUio,
    matchedPerson: PersonUio,
) {
    Row(
        modifier = Modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        AsyncImage(
            model = currentUser.avatar,
            contentDescription = "First user avatar",
            modifier = Modifier
                .size(104.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop,
            error = painterResource(R.drawable.mock_portrait_4),
            placeholder = painterResource(R.drawable.mock_portrait_4),
            fallback = painterResource(R.drawable.mock_portrait_4),
        )
        Box(
            modifier = Modifier
                .size(24.dp, 4.dp)
                .background(WhiteColor.copy(0.4f)),
        )
        Box(
            modifier = Modifier
                .size(108.dp)
                .clip(CircleShape)
                .background(
                    color = WhiteColor.copy(0.4f),
                    shape = CircleShape,
                ),
        ) {
            AsyncImage(
                model = matchedPerson.avatar,
                contentDescription = "Second user avatar",
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxSize(),
                contentScale = ContentScale.Crop,
                error = painterResource(R.drawable.mock_portrait_4),
                placeholder = painterResource(R.drawable.mock_portrait_4),
                fallback = painterResource(R.drawable.mock_portrait_4),
            )
        }
    }
}
