package com.example.jordaninfo

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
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
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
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
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFD32F2F),
                        Color(0xFF880E4F),
                        Color.Black
                    )
                )
            )
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            // Imagen con efecto brillante
            Box(
                modifier = Modifier
                    .size(220.dp)
                    .background(Color.Transparent, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .blur(40.dp)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(Color(0xFFFF5252), Color.Transparent)
                            ),
                            CircleShape
                        )
                )
                Image(
                    painter = painterResource(id = R.drawable.fotoprincipal),
                    contentDescription = "Logo Jordan",
                    modifier = Modifier
                        .size(180.dp)
                        .clip(CircleShape)
                        .border(3.dp, Color.White, CircleShape)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Título
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Historia de la Marca Jordan",
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 30.sp,
                    textAlign = TextAlign.Center
                )
                Box(
                    modifier = Modifier
                        .padding(top = 6.dp)
                        .height(3.dp)
                        .width(120.dp)
                        .background(Color(0xFFE10600), RoundedCornerShape(50))
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Texto en una tarjeta translúcida
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, RoundedCornerShape(16.dp))
                    .background(Color(0xAA1C1C1C), RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                Text(
                    text = "La marca Air Jordan fue fundada por Nike en 1984 tras el fichaje de Michael Jordan. En 1985 se lanzaron las Air Jordan 1, las zapatillas que cambiaron la historia del deporte y la moda.\n\n" +
                            "Desde entonces, cada modelo ha combinado innovación, rendimiento y estilo, convirtiendo a Air Jordan en un símbolo de cultura y éxito dentro y fuera de la cancha.",
                    color = Color(0xFFF5F5F5),
                    fontSize = 16.sp,
                    textAlign = TextAlign.Justify
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Botones con efecto de luz
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                JordanButton(
                    text = "Ver Tipos de Zapatillas",
                    color = Color(0xFFE10600),
                    onClick = onButtonClick
                )
                JordanButton(
                    text = "Jugar Trivia",
                    color = Color(0xFF2C2C2C),
                    onClick = onTriviaClick
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "“It's gotta be the shoes.” – Michael Jordan",
                color = Color.LightGray,
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun JordanButton(text: String, color: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = color),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(14.dp))
            .height(55.dp)
    ) {
        Text(
            text = text,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 17.sp
        )
    }
}
