package k.itindr.shared.ui.components.navbar

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import k.itindr.navigation.Destinations

@Composable
fun BottomNavigationBar() {
    NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
        Destinations
    }
}