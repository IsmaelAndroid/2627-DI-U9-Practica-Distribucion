package es.dam.linterna

import es.dam.comun.MiApp

// ───────────────────────────────────────────────────────────────────
//  🟢 5 · CONTROL ANTES DE PUBLICAR
//  QUÉ FALLA: dice que sí a todo, también a una app de pruebas.
//  LA REGLA:  no se publica una app de depuración ni una firmada con
//             la clave de pruebas.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return !app.esDepuracion && app.firmante != "Android Debug"
//
//  ! significa «no», && significa «y además», != significa «distinto de».
// ───────────────────────────────────────────────────────────────────
fun sePuedePublicar(app: MiApp): Boolean {
    return true
}
