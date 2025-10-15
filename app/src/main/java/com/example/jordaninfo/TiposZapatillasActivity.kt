package com.example.jordaninfo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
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

    Column(
        modifier = modifier
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Vista Info de Zapatillas",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Cada zapatilla en tarjeta separada
        zapatillaCard(
            modelo = "Jordan 1 (1985)",
            caracteristicas = """
                Primera zapatilla de la línea. Fue diseñada por Peter Moore. Se hizo famosa por su controversia: la NBA las prohibió inicialmente por no cumplir con las reglas de uniformidad, pero Jordan continuó usándolas, lo que las hizo aún más populares.
                Estilo: Alta y baja (mid). Su diseño, con el logo del "Alas" y el "Nike Swoosh", se convirtió en un clásico.
            """.trimIndent()
        )

        zapatillaCard(
            modelo = "Jordan 2 (1986)",
            caracteristicas = """
                Diseñadas por Peter Moore y Bruce Kilgore, las Jordan 2 tuvieron un diseño más elegante y sin el logo de Nike en el lateral (solo el logo de Jordan).
                Estilo: Zapatilla más ligera y de lujo, fabricada en Italia.
            """.trimIndent()
        )

        zapatillaCard(
            modelo = "Jordan 3 (1988)",
            caracteristicas = """
                Diseñadas por Tinker Hatfield, fueron las primeras en incorporar el icónico "elephant print" (el estampado de elefante) y el Air-Sole visible en el talón. También introdujeron el famoso logo de "Jumpman".
                Innovación: Primer modelo con visibilidad en el Air-Sole y el diseño de la lengüeta con el logo "Jumpman".
            """.trimIndent()
        )

        zapatillaCard(
            modelo = "Jordan 4 (1989)",
            caracteristicas = """
                Diseño más agresivo y con más perforaciones para mayor ventilación. Esta zapatilla marcó la diferencia en términos de soporte y confort.
                Innovación: Mejor sistema de amortiguación, el "mesh" en la parte superior mejoró la transpirabilidad.
            """.trimIndent()
        )

        zapatillaCard(
            modelo = "Jordan 5 (1990)",
            caracteristicas = """
                Inspiradas en los aviones de combate, las Jordan 5 fueron un éxito por su diseño futurista y su innovadora suela con detalles reflectantes.
                Innovación: Suela de goma translúcida, detalles reflectantes y un diseño más agresivo.
            """.trimIndent()
        )

        zapatillaCard(
            modelo = "Jordan 6 (1991)",
            caracteristicas = """
                Famosas por ser las zapatillas que Michael Jordan usó cuando ganó su primer campeonato de la NBA con los Chicago Bulls. Fueron diseñadas por Tinker Hatfield.
                Innovación: Mejor ajuste, sistema de entrelazado de cordones y más soporte en el tobillo.
            """.trimIndent()
        )

        zapatillaCard(
            modelo = "Jordan 7 (1992)",
            caracteristicas = """
                Las Jordan 7 se inspiraron en los diseños africanos y las zapatillas de baloncesto de los años 90. Jordan las usó durante los Juegos Olímpicos de Barcelona 1992, donde el equipo de baloncesto de EE.UU. ganó la medalla de oro.
                Innovación: Nuevos materiales de alta calidad y mayor confort en la amortiguación.
            """.trimIndent()
        )

        zapatillaCard(
            modelo = "Jordan 8 (1993)",
            caracteristicas = """
                Diseño robusto, con una parte superior de neopreno que ofrecía más soporte y estabilidad. Con el "cross-strap" (correa cruzada) sobre el tobillo.
                Innovación: Mejor estabilidad y soporte, además de un diseño más compacto.
            """.trimIndent()
        )

        zapatillaCard(
            modelo = "Jordan 9 (1994)",
            caracteristicas = """
                Estas fueron las primeras zapatillas que Michael Jordan usó tras su primer retiro del baloncesto. Tuvieron un diseño más estilizado y deportivo, con detalles inspirados en el mundo del automovilismo.
                Innovación: Introducción de una suela con más tracción y un diseño único en la parte superior.
            """.trimIndent()
        )

        zapatillaCard(
            modelo = "Jordan 10 (1995)",
            caracteristicas = """
                Este modelo simbolizaba el retorno de Jordan al baloncesto después de su retiro. El diseño incluía una lista de los logros de Jordan en la suela.
                Innovación: Más ligera y flexible que las versiones anteriores, con un diseño minimalista.
            """.trimIndent()
        )

        zapatillaCard(
            modelo = "Jordan 11 (1996)",
            caracteristicas = """
                Estas zapatillas se hicieron aún más famosas por su uso durante la temporada 1995-1996, cuando los Bulls ganaron el campeonato. Su diseño fue diseñado por Tinker Hatfield.
                Innovación: Primera zapatilla de baloncesto con una suela de goma translúcida y un toque de charol en la parte superior.
            """.trimIndent()
        )

        zapatillaCard(
            modelo = "Jordan 12 (1997)",
            caracteristicas = """
                Fueron las zapatillas que usó Jordan durante su quinto campeonato de la NBA. Fueron diseñadas por Wilson Smith y están inspiradas en la cultura japonesa y el diseño de la aviación.
                Innovación: Tecnología de amortiguación más avanzada y mayor soporte en la parte delantera del pie.
            """.trimIndent()
        )
    }
}

@Composable
fun zapatillaCard(modelo: String, caracteristicas: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(
                text = modelo,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = caracteristicas,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
