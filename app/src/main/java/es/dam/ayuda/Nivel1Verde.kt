package es.dam.ayuda

/* ═══════════════════════════════════════════════════════════════════
 *  🟢 NIVEL VERDE · Copia, pega y mira qué cambia        (10 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  A la app de una biblioteca le falta la documentación: 5 cosas.
 *  La solución de cada una está en el comentario:
 *
 *    1. Lee qué falla y ejecuta la app para verlo.
 *    2. Copia el código de la SOLUCIÓN (sin las barras //).
 *    3. Pégalo donde te dice, ejecuta y mira el Comprobador.
 */

// La pantalla «perfil» no tiene ayuda propia, a propósito
val ayudasVerde = listOf(
    Ayuda("buscar", "Buscar un libro", "Escribe el título y pulsa la lupa."),
    Ayuda("reservar", "Reservar un libro", "Pulsa Reservar. Tienes 3 días para recogerlo."),
)

// ───────────────────────────────────────────────────────────────────
//  🟢 1 · AYUDA EN LÍNEA (el texto pequeño debajo de un campo)
//  QUÉ FALLA: «Escribe aquí» no ayuda: eso ya se sabe.
//  LA REGLA:  di qué hay que escribir y dónde se encuentra.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return "Son 8 cifras. Están detrás del carné."
// ───────────────────────────────────────────────────────────────────
fun verdeAyudaCampo(): String {
    return "Escribe aquí"
}

// ───────────────────────────────────────────────────────────────────
//  🟢 2 · AYUDA CONTEXTUAL (sabe en qué pantalla estás)
//  QUÉ FALLA: pulses la pantalla que pulses, sale la ayuda general.
//  LA REGLA:  se busca la ayuda por su clave. Si no hay, la general:
//             nunca se deja un hueco vacío.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return ayudas.firstOrNull { it.clave == clave } ?: ayudaGeneral
//
//  firstOrNull devuelve la primera que coincide, o null si no hay.
//  ?: significa «y si es null, usa esto otro».
// ───────────────────────────────────────────────────────────────────
fun verdeAyudaPara(ayudas: List<Ayuda>, clave: String): Ayuda {
    return ayudaGeneral
}

// ───────────────────────────────────────────────────────────────────
//  🟢 3 · TUTORIAL (los pasos para hacer algo la primera vez)
//  QUÉ FALLA: «Reserva un libro» dice qué hacer, pero no cómo.
//  LA REGLA:  pasos cortos que empiezan por un verbo. El último se
//             puede comprobar.
//
//  ✅ SOLUCIÓN · cambia la línea del return por estas:
//
//    return listOf(
//        "Abre Buscar y escribe el título.",
//        "Pulsa el libro que quieras.",
//        "Pulsa Reservar.",
//        "Comprueba que sale en tu perfil.",
//    )
// ───────────────────────────────────────────────────────────────────
fun verdeTutorial(): List<String> {
    return listOf("Reserva un libro.")
}

// ───────────────────────────────────────────────────────────────────
//  🟢 4 · DATOS GUARDADOS
//  QUÉ FALLA: no dice cuándo se borra el fichero. Es lo que casi todo
//             el mundo olvida.
//  LA REGLA:  de cada dato: qué es, de qué tipo, dónde está y cuándo
//             se borra.
//
//  ✅ SOLUCIÓN · cambia la línea de seBorra por esta:
//
//    seBorra = "al desinstalar la app",
// ───────────────────────────────────────────────────────────────────
fun verdeDato(): Dato {
    return Dato(
        nombre = "biblioteca.md",
        tipo = "texto Markdown",
        donde = "en la carpeta interna de la app",
        seBorra = "",
    )
}

// ───────────────────────────────────────────────────────────────────
//  🟢 5 · MANUAL (lo escribe la propia app)
//  QUÉ FALLA: el manual está casi vacío.
//  LA REGLA:  los datos salen de la app y no se copian a mano. Si
//             cambia la versión o un paso, el manual cambia solo.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return "# Manual de la biblioteca\nVersión: $version\n${enLista(pasos)}"
//
//  # es un título en Markdown y \n es un salto de línea.
// ───────────────────────────────────────────────────────────────────
fun verdeManual(version: String, pasos: List<String>): String {
    return "Manual"
}
