package es.dam.calculadora

import es.dam.comun.MiApp

// ───────────────────────────────────────────────────────────────────
//  🟡 5 · CONTROL ANTES DE PUBLICAR
//  PASOS:
//    1. Borra true y escribe app.esDepuracion con una ! delante:
//       «no es de depuración».
//    2. Detrás, escribe && para añadir otra condición.
//    3. La otra condición: app.firmante distinto de "Android Debug".
//       «Distinto de» se escribe !=
// ───────────────────────────────────────────────────────────────────
fun sePuedePublicar(app: MiApp): Boolean {
    return true
}
