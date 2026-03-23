package k.itindr.shared.ui.components.chip

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import k.itindr.theme.BlackColor
import k.itindr.theme.WhiteColor

@Composable
fun InterestChip(
    label: String,
) {
    AssistChip(
        onClick = {},
        label = {
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
            )
        },
        enabled = false,
        shape = CircleShape,
        colors = AssistChipDefaults.assistChipColors(
            disabledContainerColor = BlackColor.copy(0.5f),
            disabledLabelColor = WhiteColor,
        ),
        border = AssistChipDefaults.assistChipBorder(false),
    )
}
