package k.itindr.features.match

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import k.itindr.R
import ru.k.core_navigation.navigation.PersonUio
import k.itindr.features.match.components.MatchPersonsComponent
import ru.k.core_ui.theme.BlackColor
import ru.k.core_ui.theme.ITindrTheme

@Composable
fun MatchScreen(
    currentUser: PersonUio,
    matchedPerson: PersonUio,
    navigateToNewChat: (String) -> Unit,
) {
    MatchScreenUi(currentUser, matchedPerson)
}

@Composable
private fun MatchScreenUi(
    currentUser: PersonUio,
    matchedPerson: PersonUio,
) {

    Scaffold(
        containerColor = Color.Transparent,
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(
                    top = padding.calculateTopPadding() + 8.dp,
                    bottom = 24.dp,
                )
                .fillMaxSize(),
        ) {
            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(horizontal = 45.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(32.dp),
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_match),
                    contentDescription = "Match image",
                    modifier = Modifier.fillMaxWidth(),
                    contentScale = ContentScale.FillWidth,
                )
                MatchPersonsComponent(currentUser, matchedPerson)
                Text(
                    text = stringResource(R.string.match),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
            Button(
                onClick = {

                },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 24.dp)
                    .fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.onBackground,
                ),
                shape = MaterialTheme.shapes.large,
            ) {
                Text(
                    text = stringResource(R.string.send_message),
                    style = MaterialTheme.typography.titleSmall,
                    color = BlackColor,
                    modifier = Modifier
                        .padding(vertical = 18.dp),
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MatchScreenUiPreview() {
    ITindrTheme {
        val person1 = PersonUio(
            id = "1",
            picture = "",
            name = "Анна, 24",
            isLiked = false,
            interests = listOf("Дизайн", "Фотография", "Путешествия"),
            description = "Дизайнер интерьеров. Люблю создавать уют и красоту вокруг."
        )

        val person2 = PersonUio(
            id = "2",
            picture = "",
            name = "Максим, 27",
            isLiked = false,
            interests = listOf("Kotlin", "Спорт", "Музыка"),
            description = "Android разработчик. В поисках единомышленника для совместных проектов и прогулок."
        )
        MatchScreen(person1, person2) {

        }
    }
}
