package es.dam.ayuda

/*
 * Piezas comunes a los tres niveles. NO hace falta tocar este fichero.
 */

/** La ayuda de una pantalla. La clave dice de qué pantalla es. */
data class Ayuda(val clave: String, val titulo: String, val texto: String)

/** La que se enseña cuando una pantalla no tiene ayuda propia. */
val ayudaGeneral = Ayuda("general", "Ayuda general", "Elige una pantalla. Si tienes dudas, pregunta en el mostrador.")

/** La ficha de un dato que guarda la app. */
data class Dato(val nombre: String, val tipo: String, val donde: String, val seBorra: String)

/** Numera los pasos, uno por línea: «1. Abre…», «2. Pulsa…». */
fun enLista(pasos: List<String>): String = pasos.mapIndexed { i, paso -> "${i + 1}. $paso" }.joinToString("\n")

/** Un nivel de la práctica: una app de mentira y las cinco funciones que escribes tú. */
class Nivel(
    val nombre: String,
    val app: String,
    val campo: String,
    val pantallas: List<String>,
    val ayudas: List<Ayuda>,
    val fichero: String,
    val ayudaCampo: () -> String,
    val ayudaPara: (ayudas: List<Ayuda>, clave: String) -> Ayuda,
    val tutorial: () -> List<String>,
    val dato: () -> Dato,
    val manual: (version: String, pasos: List<String>) -> String,
)
