@file:Suppress("MagicNumber")
package k.itindr.shared.ui.components.chip

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.k.core_ui.theme.BlackColor
import ru.k.core_ui.theme.WhiteColor

@Composable
fun InterestChip(
    label: String,
) {
    Box(
        modifier = Modifier
            .heightIn(min = 24.dp)
            .background(BlackColor.copy(0.5f), CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = WhiteColor,
            modifier = Modifier.padding(horizontal = 12.dp),
        )
    }
}
