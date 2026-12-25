package es.dam.ayuda

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * Prueba tus cinco funciones y dice cuáles están bien.
 * NO hace falta tocar este fichero.
 */

private data class Resultado(val nombre: String, val bien: Boolean, val detalle: String)

private fun revisarContextual(nivel: Nivel): Resultado {
    val nombre = "2 · Ayuda contextual"
    val propias = nivel.ayudas.all { a -> runCatching { nivel.ayudaPara(nivel.ayudas, a.clave) }.getOrNull() == a }
    val desconocida = runCatching { nivel.ayudaPara(nivel.ayudas, "no existe") }.getOrNull()
    return when {
        !propias -> Resultado(nombre, false, "cada pantalla tiene que enseñar su propia ayuda")
        desconocida != ayudaGeneral -> Resultado(nombre, false, "si una pantalla no tiene ayuda, sale la general")
        else -> Resultado(nombre, true, "")
    }
}

private fun revisar(nivel: Nivel): List<Resultado> {
    val campo = nivel.ayudaCampo()
    val pasos = nivel.tutorial()
    val dato = nivel.dato()
    val vacios = listOf("nombre" to dato.nombre, "tipo" to dato.tipo, "donde" to dato.donde, "seBorra" to dato.seBorra)
        .filter { it.second.isBlank() }.map { it.first }
    val prueba = listOf("Abre la prueba.", "Pulsa el botón.")
    val manual = nivel.manual("9.9", prueba)

    return listOf(
        Resultado("1 · Ayuda en línea", campo.split(" ").size >= 5 && campo.any(Char::isDigit),
            "tiene que decir cuántas cifras son y dónde se miran"),
        revisarContextual(nivel),
        Resultado("3 · Tutorial", pasos.size >= 3 && pasos.none { it.isBlank() },
            "pasos escritos: ${pasos.size}. Tienen que ser 3 o más"),
        Resultado("4 · Datos guardados", vacios.isEmpty() && dato.nombre == nivel.fichero,
            if (vacios.isEmpty()) "el fichero se llama ${nivel.fichero}" else "falta: ${vacios.joinToString()}"),
        Resultado("5 · Manual", manual.startsWith("# ") && "9.9" in manual && prueba.all { it in manual },
            when {
                !manual.startsWith("# ") -> "tiene que empezar por un título de Markdown: # y un espacio"
                "9.9" !in manual -> "falta la versión"
                else -> "faltan los pasos"
            }),
    )
}

@Composable
fun Comprobador(nivel: Nivel) {
    val resultados = remember { revisar(nivel) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text("Comprobador: ${resultados.count { it.bien }} de 5", style = MaterialTheme.typography.titleMedium)
            resultados.forEach {
                Text((if (it.bien) "✅ " else "❌ ") + it.nombre)
                if (!it.bien) Text(it.detalle, Modifier.padding(start = 26.dp), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
