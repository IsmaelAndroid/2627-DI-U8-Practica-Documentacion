package es.dam.ayuda

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import java.io.File

/*
 * Una app de mentira con su documentación dentro.
 * NO hace falta tocar este fichero: aquí se usan tus cinco funciones.
 */

@Composable
fun PantallaApp(nivel: Nivel) {
    val contexto = LocalContext.current
    var pantalla by remember { mutableStateOf(nivel.pantallas.first()) }
    var escrito by remember { mutableStateOf("") }
    var aviso by remember { mutableStateOf("") }

    // La versión se lee del móvil: no se escribe a mano, así nunca se queda vieja
    val version = remember {
        contexto.packageManager.getPackageInfo(contexto.packageName, 0).versionName.orEmpty()
    }
    val ayuda = runCatching { nivel.ayudaPara(nivel.ayudas, pantalla) }
        .getOrDefault(Ayuda("", "⚠️ Se ha roto", "Esta pantalla no tiene ayuda y tu código no lo tiene en cuenta."))
    val pasos = nivel.tutorial()
    val dato = nivel.dato()
    val manual = nivel.manual(version, pasos)

    OutlinedCard(Modifier.fillMaxWidth(), colors = CardDefaults.outlinedCardColors(containerColor = Color.White)) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(nivel.app, style = MaterialTheme.typography.titleLarge)
            OutlinedTextField(
                value = escrito, onValueChange = { escrito = it }, singleLine = true,
                label = { Text(nivel.campo) },
                supportingText = { Text(nivel.ayudaCampo()) },
                modifier = Modifier.fillMaxWidth(),
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                nivel.pantallas.forEach {
                    FilterChip(selected = it == pantalla, onClick = { pantalla = it }, label = { Text(it) })
                }
            }
            Column(Modifier.fillMaxWidth().background(Color(0xFFE3F2FD)).padding(8.dp)) {
                Text("❓ ${ayuda.titulo}", style = MaterialTheme.typography.titleSmall)
                Text(ayuda.texto, style = MaterialTheme.typography.bodyMedium)
            }

            Text("Primeros pasos", style = MaterialTheme.typography.titleSmall)
            Text(enLista(pasos), style = MaterialTheme.typography.bodyMedium)

            Text("Qué guarda esta app", style = MaterialTheme.typography.titleSmall)
            Text(
                "Fichero: ${dato.nombre}\nTipo: ${dato.tipo}\nDónde está: ${dato.donde}\nSe borra: ${dato.seBorra}",
                style = MaterialTheme.typography.bodyMedium,
            )

            Text("El manual", style = MaterialTheme.typography.titleSmall)
            Text(
                manual, style = MaterialTheme.typography.bodySmall, fontFamily = FontFamily.Monospace,
                modifier = Modifier.fillMaxWidth().background(Color(0xFFF3F3F3)).padding(8.dp),
            )
            Button(onClick = {
                val fichero = File(contexto.filesDir, nivel.fichero)
                fichero.writeText(manual)
                aviso = "Guardado: ${fichero.name} (${fichero.length()} bytes)"
            }) { Text("Guardar el manual") }
            if (aviso.isNotEmpty()) Text(aviso)
        }
    }
}
