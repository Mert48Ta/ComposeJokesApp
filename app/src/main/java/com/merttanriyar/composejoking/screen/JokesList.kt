package com.merttanriyar.composejoking.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.merttanriyar.composejoking.model.JokeModel

@Composable
fun JokesList(jokes: List<JokeModel>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 12.dp) // Listenin başına ve sonuna boşluk
    ) {
        items(jokes) { joke ->
            JokesRow(joke)
        }
    }
}

@Composable
fun JokesRow(joke: JokeModel) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E1E1E) // Saf siyah yerine çok koyu gri (daha derinlikli durur)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            if (joke.type == "twopart") { // delivery kontrolü yerine tip kontrolü daha sağlamdır
                Text(
                    text = joke.setup ?: "",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color(0xFFFFD700), // Altın sarısı
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = joke.delivery ?: "",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.9f),
                    fontStyle = FontStyle.Italic
                )
            } else {
                Text(
                    text = joke.joke ?: "", // Modelinde "joke" ise joke, "jokes" ise jokes olarak
                    // düzeltmelisin
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White
                )
            }

            // Alt kısma kategori etiketi ekleyelim (Opsiyonel ama şık durur)
            Text(
                text = "#${joke.category}",
                modifier = Modifier.padding(top = 12.dp),
                style = MaterialTheme.typography.labelSmall,
                color = Color.Gray
            )
        }
    }
}