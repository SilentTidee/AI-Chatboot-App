package com.example.aichatbot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowCompat
import androidx.lifecycle.ViewModelProvider
import com.example.aichatbot.ui.theme.EasyBotTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        val chatViewModel = ViewModelProvider(this)[ChatViewModel::class.java]


        setContent {
            EasyBotTheme {
                Scaffold (modifier=Modifier.fillMaxSize(),
                    contentWindowInsets = WindowInsets(0,0,0,0),
                    ) {innerPadding->
                    ChatPage(modifier = Modifier.padding(innerPadding),
                        viewModel = chatViewModel)
                }
            }

        }
    }
}

