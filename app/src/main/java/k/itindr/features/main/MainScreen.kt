package k.itindr.features.main

import android.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import k.itindr.R
import k.itindr.theme.ITindrTheme

@Composable
fun MainScreen() {
    MainScreenUi()
}

@Composable
fun MainScreenUi(

) {
    Scaffold(
        bottomBar = {
            // TODO("create bottom bar")
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.ic_text_logo),
                contentDescription = "Application logo",
                modifier = Modifier
                    .size(120.dp, 48.dp)
                    .padding(top = 8.dp)
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .background(
                        MaterialTheme.colorScheme.error,
                        MaterialTheme.shapes.large,
                    )
            ) {

            }
        }
    }
}

@Preview(showBackground = true, device = Devices.PIXEL_9)
@Composable
private fun MainScreenUiPreview() {
    ITindrTheme {
        MainScreenUi()
    }
}