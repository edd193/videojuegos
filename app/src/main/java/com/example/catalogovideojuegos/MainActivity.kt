// MainActivity.kt
package com.example.catalogovideojuegos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.catalogovideojuegos.ui.theme.CatalogoVideojuegosTheme

data class Game(
    val titulo: String,
    val plataforma: String,
    val imagen: Int
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CatalogoVideojuegosTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GameList()
                }
            }
        }
    }
}

@Composable
fun GameList() {

    val juegos = listOf(
        Game("The Legend of Zelda", "Nintendo Switch", R.drawable.zelda),
        Game("God of War Ragnarok", "PlayStation 5", R.drawable.gow),
        Game("Halo Infinite", "Xbox Series X", R.drawable.halo),
        Game("Minecraft", "Multiplataforma", R.drawable.minecraft),
        Game("Cyberpunk 2077", "PC", R.drawable.cyberpunk),
        Game("Resident Evil 4", "PlayStation 5", R.drawable.re4),
        Game("EA Sports FC 25", "Multiplataforma", R.drawable.fc25),
        Game("Super Mario Wonder", "Nintendo Switch", R.drawable.mario),
        Game("Red Dead Redemption 2", "PC", R.drawable.rdr2),
        Game("Fornite", "Multiplataforma", R.drawable.fornite)
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        items(juegos) { juego ->
            GameCard(juego)
        }
    }
}

@Composable
fun GameCard(game: Game) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(id = game.imagen),
                contentDescription = game.titulo,
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {

                Text(
                    text = game.titulo,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = game.plataforma,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}