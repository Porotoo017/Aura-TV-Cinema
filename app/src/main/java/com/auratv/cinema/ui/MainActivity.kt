package com.auratv.cinema.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.auratv.cinema.data.model.MediaItem
import com.auratv.cinema.ui.screens.HomeScreen
import com.auratv.cinema.ui.screens.PlayerScreen
import com.auratv.cinema.ui.theme.DarkColorScheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = DarkColorScheme) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    var selectedItem by remember { mutableStateOf<MediaItem?>(null) }

                    if (selectedItem == null) {
                        HomeScreen(onItemSelected = { selectedItem = it })
                    } else {
                        PlayerScreen(
                            title = selectedItem!!.title,
                            videoUrl = selectedItem!!.videoUrl,
                            onBack = { selectedItem = null }
                        )
                    }
                }
            }
        }
    }
}
