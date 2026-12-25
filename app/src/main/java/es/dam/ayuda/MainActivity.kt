package es.dam.ayuda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * Las tres pestañas de la práctica. NO hace falta tocar este fichero.
 * Tu trabajo está en Nivel1Verde.kt, Nivel2Amarillo.kt y Nivel3Rojo.kt.
 */
private val niveles = listOf(
    Nivel(
        "🟢 Verde", "Biblioteca", "Número de carné", listOf("buscar", "reservar", "perfil"), ayudasVerde, "biblioteca.md",
        ::verdeAyudaCampo, ::verdeAyudaPara, ::verdeTutorial, ::verdeDato, ::verdeManual,
    ),
    Nivel(
        "🟡 Amarillo", "Gimnasio", "Código de socio", listOf("clases", "rutina", "pagos"), ayudasAmarillo, "gimnasio.md",
        ::amarilloAyudaCampo, ::amarilloAyudaPara, ::amarilloTutorial, ::amarilloDato, ::amarilloManual,
    ),
    Nivel(
        "🔴 Rojo", "Veterinario", "Número de chip", listOf("citas", "vacunas", "fotos"), ayudasRojo, "veterinario.md",
        ::rojoAyudaCampo, ::rojoAyudaPara, ::rojoTutorial, ::rojoDato, ::rojoManual,
    ),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { MaterialTheme { AppAyuda() } }
    }
}

@Composable
fun AppAyuda() {
    var elegido by rememberSaveable { mutableIntStateOf(0) }
    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.safeDrawingPadding()) {
            PrimaryTabRow(selectedTabIndex = elegido) {
                niveles.forEachIndexed { i, nivel ->
                    Tab(selected = elegido == i, onClick = { elegido = i }, text = { Text(nivel.nombre) })
                }
            }
            key(elegido) {
                Column(
                    Modifier.verticalScroll(rememberScrollState()).padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Comprobador(niveles[elegido])
                    PantallaApp(niveles[elegido])
                }
            }
        }
    }
}
