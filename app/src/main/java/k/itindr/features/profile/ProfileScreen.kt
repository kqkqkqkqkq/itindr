package k.itindr.features.profile

import android.content.Intent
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import k.itindr.AuthActivity
import k.itindr.di.daggerViewModel

@Composable
fun ProfileScreen(onEditNavigate: () -> Unit) {

    val viewModel = daggerViewModel<ProfileViewModel>()

    ProfileScreenUi(onEditNavigate, viewModel)
}

@Composable
fun ProfileScreenUi(
    onEditNavigate: () -> Unit,
    viewModel: ProfileViewModel,
) {

    val state = viewModel.state.collectAsStateWithLifecycle()

    val viewModel = daggerViewModel<ProfileViewModel>()
    val context = LocalContext.current

    Scaffold(
        containerColor = Color.Transparent,
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = state.value.profile?.userId ?: "Profile",
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleMedium
            )
            Button(
                onClick = {
                    viewModel.logout() {
                        val intent = Intent(context, AuthActivity::class.java).apply {
                            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        }
                        context.startActivity(intent)
                    }
                },
            ) {
                Text(
                    text = "Edit",
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.titleMedium,
                )
            }
        }
    }
}
