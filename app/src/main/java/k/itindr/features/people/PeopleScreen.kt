package k.itindr.features.people

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.k.core_ui.theme.ITindrTheme

@Composable
fun PeopleScreen(onNavigateToPeopleDetails: (Int) -> Unit) {
    PeopleScreenUi(onNavigateToPeopleDetails)
}

@Composable
fun PeopleScreenUi(
    onNavigateToPeopleDetails: (Int) -> Unit
) {
    val people = (1..2)

    Scaffold(
        containerColor = Color.Transparent,
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .testTag(PeopleScreenTestTag.MAIN_CONTAINER),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "People",
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleMedium
            )
            people.forEach { id ->
                Button(
                    onClick = { onNavigateToPeopleDetails(id) }
                ) {
                    Text(
                        text = "People $id",
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, device = Devices.PIXEL_9)
@Composable
private fun PeopleScreenUiPreview() {
    ITindrTheme {
        PeopleScreenUi {}
    }
}
