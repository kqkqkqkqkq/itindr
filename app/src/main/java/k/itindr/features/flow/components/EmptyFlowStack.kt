package k.itindr.features.flow.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import k.itindr.R
import k.itindr.features.flow.models.PersonUio

@Composable
fun EmptyFlowStack(
    liked: List<PersonUio>,
    disliked: List<PersonUio>,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = stringResource(R.string.empty_flow_list),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(32.dp),
        )
        Text(
            text = "People you like: ${liked.joinToString(", ") { it.name }}",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(32.dp),
        )
        Text(
            text = "People you dislike: ${disliked.joinToString(", ") { it.name }}",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(32.dp),
        )
    }
}