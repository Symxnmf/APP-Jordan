package com.example.jordaninfo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jordaninfo.ui.theme.JordanInfoTheme

class TiposZapatillasActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JordanInfoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TiposZapatillasScreen(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    )
                }
            }
        }
    }
}

@Composable
fun TiposZapatillasScreen(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()

    Box(
        modifier = modifier
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFD32F2F),
                        Color(0xFF880E4F),
                        Color.Black
                    )
                )
            )
            .verticalScroll(scrollState)
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Título principal con gradiente
            Text(
                text = "Air Jordan: Historia de los Modelos",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
            )
            Box(
                modifier = Modifier
                    .padding(top = 6.dp, bottom = 24.dp)
                    .height(3.dp)
                    .width(140.dp)
                    .background(Color(0xFFE10600), RoundedCornerShape(50))
            )

            // Lista completa de zapatillas
            val zapatillas = listOf(
                Triple("Jordan 1 (1985)", """
                    Primera zapatilla de la línea. Diseñada por Peter Moore. 
                    Se hizo famosa por su controversia: la NBA las prohibió, pero Jordan siguió usándolas.
                    Estilo: Alta y baja (mid). Diseño clásico con el logo “Alas” y el Swoosh.
                """.trimIndent(), R.drawable.jordan1),

                Triple("Jordan 2 (1986)", """
                    Diseñadas por Peter Moore y Bruce Kilgore. Fabricadas en Italia con materiales de lujo.
                    Innovación: sin logo de Nike en los laterales.
                """.trimIndent(), R.drawable.jordan2),

                Triple("Jordan 3 (1988)", """
                    Diseñadas por Tinker Hatfield. Introdujeron el logo Jumpman y el “elephant print”.
                    Innovación: Air visible en el talón.
                """.trimIndent(), R.drawable.jordan3),

                Triple("Jordan 4 (1989)", """
                    Con diseño más agresivo y rejilla lateral para ventilación.
                    Innovación: mejor sistema de amortiguación y soporte.
                """.trimIndent(), R.drawable.jordan4),

                Triple("Jordan 5 (1990)", """
                    Inspiradas en aviones de combate. Diseño futurista con detalles reflectantes.
                    Innovación: suela translúcida y estilo agresivo.
                """.trimIndent(), R.drawable.jordan5),

                Triple("Jordan 6 (1991)", """
                    Usadas por Jordan en su primer campeonato NBA.
                    Innovación: mejor soporte en el talón y sistema de cordones mejorado.
                """.trimIndent(), R.drawable.jordan6),

                Triple("Jordan 7 (1992)", """
                    Inspiradas en los patrones africanos y usadas en los JJOO de Barcelona.
                    Innovación: materiales más ligeros y mejor amortiguación.
                """.trimIndent(), R.drawable.jordan7),

                Triple("Jordan 8 (1993)", """
                    Diseño robusto con correas cruzadas y neopreno para mayor soporte.
                    Innovación: estabilidad mejorada y diseño compacto.
                """.trimIndent(), R.drawable.jordan8),

                Triple("Jordan 9 (1994)", """
                    Primer modelo tras su primer retiro. Inspiradas en el automovilismo.
                    Innovación: suela con más tracción y diseño global.
                """.trimIndent(), R.drawable.jordan9),

                Triple("Jordan 10 (1995)", """
                    Simbolizan el regreso de Jordan. Incluyen sus logros en la suela.
                    Innovación: ligeras, flexibles y minimalistas.
                """.trimIndent(), R.drawable.jordan10),

                Triple("Jordan 11 (1996)", """
                    Famosas por el charol brillante y la suela translúcida.
                    Innovación: mezcla de elegancia y rendimiento.
                """.trimIndent(), R.drawable.jordan11),

                Triple("Jordan 12 (1997)", """
                    Inspiradas en el sol naciente japonés. Fuerza y estilo en cada detalle.
                    Innovación: amortiguación avanzada y diseño resistente.
                """.trimIndent(), R.drawable.jordan12)
            )

            zapatillas.forEach { (modelo, descripcion, imagen) ->
                ZapatillaCard(modelo, descripcion, imagen)
            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "“It’s gotta be the shoes.” – Michael Jordan",
                color = Color(0xFFBDBDBD),
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                fontSize = 15.sp,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun ZapatillaCard(modelo: String, caracteristicas: String, imagen: Int) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 20.dp)
            .shadow(10.dp, RoundedCornerShape(20.dp))
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF121212))
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = modelo,
                color = Color(0xFFE10600),
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            )

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut()
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .background(
                                Brush.radialGradient(
                                    listOf(
                                        Color(0x33E10600),
                                        Color.Transparent
                                    )
                                ),
                                shape = RoundedCornerShape(14.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = imagen),
                            contentDescription = modelo,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .clip(RoundedCornerShape(14.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = caracteristicas,
                        color = Color(0xFFE0E0E0),
                        textAlign = TextAlign.Justify,
                        lineHeight = 20.sp
                    )
                }
            }

            if (!expanded) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Toca para ver más",
                    color = Color.Gray,
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
