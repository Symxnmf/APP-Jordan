package com.example.jordaninfo

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jordaninfo.ui.theme.JordanInfoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JordanInfoTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = colorScheme.background
                ) { innerPadding ->
                    HistoriaJordanScreen(
                        modifier = Modifier.padding(innerPadding),
                        onButtonClick = {
                            startActivity(Intent(this, TiposZapatillasActivity::class.java))
                        },
                        onTriviaClick = {
                            startActivity(Intent(this, TriviaActivity::class.java))
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun HistoriaJordanScreen(
    modifier: Modifier = Modifier,
    onButtonClick: () -> Unit,
    onTriviaClick: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Logo Jordan
        Image(
            painter = painterResource(id = R.drawable.logojordan),
            contentDescription = "Logo Jordan",
            modifier = Modifier.size(160.dp)
        )

        // Título principal
        Text(
            text = "Historia de la Marca Jordan",
            color = Color(0xFFE10600), // rojo Jordan
            fontWeight = FontWeight.ExtraBold,
            fontSize = 28.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        // Texto descriptivo
        Text(
            text = "La marca Air Jordan fue fundada por Nike en 1984, tras el fichaje de Michael Jordan, quien en ese momento estaba comenzando su carrera en la NBA. Nike quería crear una línea de zapatillas exclusiva para él, y en 1985 lanzaron las Air Jordan 1, que marcarían el inicio de una larga colaboración.\n\n" +
                    "Air Jordan se convirtió rápidamente en un ícono no solo por el rendimiento en la cancha, sino también por su impacto cultural y estilístico. La marca fue diseñada para ofrecer confort, alto rendimiento y, con el tiempo, se posicionó como una de las marcas más poderosas en el mundo de la moda urbana y el baloncesto.",
            color = Color.White,
            fontSize = 16.sp,
            textAlign = TextAlign.Justify,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.weight(1f))

        // Botones en columna con ancho completo y estilo destacado
        Button(
            onClick = onButtonClick,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE10600)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Ver tipos de zapatillas", color = Color.White, fontWeight = FontWeight.Bold)
        }

        Button(
            onClick = onTriviaClick,
            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Jugar Trivia", color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}
