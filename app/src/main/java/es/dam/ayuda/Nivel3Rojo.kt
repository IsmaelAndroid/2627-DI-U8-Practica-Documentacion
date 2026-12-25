package es.dam.ayuda

/* ═══════════════════════════════════════════════════════════════════
 *  🔴 NIVEL ROJO · Escríbelo tú                          (20 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Los mismos 5 conceptos en la app de un veterinario, pero ahora
 *  solo tienes PISTAS.
 *
 *  ✍️ Escribe el código a mano, letra a letra: sin copiar y pegar.
 *  Donde pone «borra esta línea», bórrala entera y escribe la tuya.
 */

// La pantalla «fotos» no tiene ayuda propia, a propósito
val ayudasRojo = listOf(
    Ayuda("citas", "Pedir una cita", "Elige tu mascota, el día y la hora."),
    Ayuda("vacunas", "Vacunas", "En rojo, las que están caducadas."),
)

// ───────────────────────────────────────────────────────────────────
//  🔴 1 · AYUDA EN LÍNEA
//  El chip de una mascota tiene 15 cifras y viene en su cartilla.
//  💡 PISTA: ¿qué preguntaría alguien que ve el campo por primera vez?
// ───────────────────────────────────────────────────────────────────
fun rojoAyudaCampo(): String {
    return "" // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 2 · AYUDA CONTEXTUAL
//  💡 PISTA: busca la primera ayuda que tenga la misma clave.
//  💡 PISTA: la pantalla «fotos» no tiene. ¿Qué sale entonces?
//  💡 PISTA: hay un símbolo de dos caracteres que significa «y si es null…».
// ───────────────────────────────────────────────────────────────────
fun rojoAyudaPara(ayudas: List<Ayuda>, clave: String): Ayuda {
    return Ayuda("", "", "") // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 3 · TUTORIAL
//  Explica cómo pedir la primera cita, en 3 pasos o más.
//  💡 PISTA: ¿con qué tipo de palabra empieza cada paso?
//  💡 PISTA: al final, ¿cómo sabe el usuario que lo ha hecho bien?
// ───────────────────────────────────────────────────────────────────
fun rojoTutorial(): List<String> {
    return emptyList() // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 4 · DATOS GUARDADOS
//  La ficha completa de veterinario.md, que guarda esta app.
//  💡 PISTA: un Dato tiene cuatro partes. Míralas en Comun.kt.
//  💡 PISTA: la que casi todo el mundo olvida es la última.
// ───────────────────────────────────────────────────────────────────
fun rojoDato(): Dato {
    return Dato("", "", "", "") // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 5 · MANUAL
//  Tiene un título, la versión y los pasos, cada cosa en su línea.
//  💡 PISTA: ¿con qué símbolo empieza un título en Markdown?
//  💡 PISTA: la versión y los pasos ya te llegan. No los copies a mano.
//  💡 PISTA: en Comun.kt hay una función que numera los pasos.
// ───────────────────────────────────────────────────────────────────
fun rojoManual(version: String, pasos: List<String>): String {
    return "" // ✍️ borra esta línea
}
