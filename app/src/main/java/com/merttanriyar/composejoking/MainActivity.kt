package com.merttanriyar.composejoking

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.merttanriyar.composejoking.screen.JokesList
import com.merttanriyar.composejoking.ui.theme.ComposejokingTheme
import com.merttanriyar.composejoking.viewmodel.JokeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposejokingTheme {
                val navController = rememberNavController()
                // ViewModel'i burada tanımlamak mantıklı (Tüm ekranlara dağıtabilirsin)
                val jokeViewModel: JokeViewModel = viewModel()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.LightGray // Surface yerine doğrudan buradan renk verebiliriz
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        NavHost(navController = navController, startDestination = "ListScreen") {
                            composable(route = "ListScreen") {

                                // 💡 KRİTİK EKLEME: Ekran açıldığında veriyi çekmesini söyler
                                LaunchedEffect(Unit) {
                                    jokeViewModel.getDataList()
                                }

                                val jokes = jokeViewModel.jokesList

                                // Veri gelene kadar bir yükleme ekranı göstermek hoş olur
                                if (jokes.isEmpty()) {
                                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                                } else {
                                    JokesList(jokes)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
