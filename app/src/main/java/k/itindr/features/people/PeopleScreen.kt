package k.itindr.features.people

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import k.itindr.di.daggerViewModel

@Composable
fun PeopleScreen(onNavigateToPeopleDetails: (String) -> Unit) {

    val viewModel = daggerViewModel<PeopleViewModel>()

    PeopleScreenUi(onNavigateToPeopleDetails, viewModel)
}

@Composable
fun PeopleScreenUi(
    onNavigateToPeopleDetails: (String) -> Unit,
    viewModel: PeopleViewModel,
) {

    val state by viewModel.state.collectAsState()
    val buffer = 4

    Scaffold(
        containerColor = Color.Transparent,
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .testTag(PeopleScreenTestTag.MAIN_CONTAINER),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            itemsIndexed(state.peoples) { i, people ->

                if (i >= state.peoples.size - buffer && !state.isLoading) {
                    viewModel.getNextPage()
                }

                Button(
                    onClick = { onNavigateToPeopleDetails(people.id) }
                ) {
                    Text(
                        text = "People ${people.id}",
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}
