package es.dam.ayuda

/* ═══════════════════════════════════════════════════════════════════
 *  🟡 NIVEL AMARILLO · Sigue los pasos                   (15 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Las mismas 5 cosas en la app de un gimnasio.
 *  Ahora no tienes la solución, sino LOS PASOS para llegar a ella.
 *  Si te atascas, mira cómo quedó el mismo número en el nivel verde.
 */

// La pantalla «pagos» no tiene ayuda propia, a propósito
val ayudasAmarillo = listOf(
    Ayuda("clases", "Apuntarse a una clase", "Elige el día y pulsa Apuntarme."),
    Ayuda("rutina", "Tu rutina", "Marca cada ejercicio cuando lo termines."),
)

// ───────────────────────────────────────────────────────────────────
//  🟡 1 · AYUDA EN LÍNEA
//  El código de socio tiene 6 cifras y está en la tarjeta del gimnasio.
//  PASOS:
//    1. Borra «Rellena este campo», sin borrar las comillas.
//    2. Escribe una frase con cuántas cifras son.
//    3. Escribe otra frase con dónde se miran.
// ───────────────────────────────────────────────────────────────────
fun amarilloAyudaCampo(): String {
    return "Rellena este campo"
}

// ───────────────────────────────────────────────────────────────────
//  🟡 2 · AYUDA CONTEXTUAL
//  PASOS:
//    1. Borra ayudaGeneral y escribe ayudas.firstOrNull con unas llaves { }
//    2. Dentro de las llaves, compara it.clave con clave usando ==
//    3. Detrás de las llaves, escribe ?: y la ayuda que sale si no hay
//       ninguna: ayudaGeneral
// ───────────────────────────────────────────────────────────────────
fun amarilloAyudaPara(ayudas: List<Ayuda>, clave: String): Ayuda {
    return ayudaGeneral
}

// ───────────────────────────────────────────────────────────────────
//  🟡 3 · TUTORIAL
//  Explica cómo apuntarse a una clase por primera vez.
//  PASOS:
//    1. Dentro de listOf( ), cambia el texto por el primer paso.
//       Empieza por un verbo: Abre…
//    2. Pon una coma y escribe el segundo entre comillas: Elige…
//    3. Añade el tercero igual: Pulsa…
//    4. Termina con uno que se pueda comprobar: Comprueba que…
// ───────────────────────────────────────────────────────────────────
fun amarilloTutorial(): List<String> {
    return listOf("Apúntate a una clase.")
}

// ───────────────────────────────────────────────────────────────────
//  🟡 4 · DATOS GUARDADOS
//  PASOS:
//    1. En donde, escribe entre las comillas en qué carpeta está:
//       en la carpeta interna de la app.
//    2. En seBorra, escribe cuándo desaparece esa carpeta: piensa en
//       qué pasa cuando quitas la app del móvil.
// ───────────────────────────────────────────────────────────────────
fun amarilloDato(): Dato {
    return Dato(
        nombre = "gimnasio.md",
        tipo = "texto Markdown",
        donde = "",
        seBorra = "",
    )
}

// ───────────────────────────────────────────────────────────────────
//  🟡 5 · MANUAL
//  Todo va dentro de las mismas comillas.
//  PASOS:
//    1. Escribe el título: una almohadilla, un espacio y
//       Manual del gimnasio
//    2. Detrás, un salto de línea \n y la versión: Versión: $version
//    3. Otro salto de línea \n y los pasos: ${enLista(pasos)}
// ───────────────────────────────────────────────────────────────────
fun amarilloManual(version: String, pasos: List<String>): String {
    return "Manual"
}
