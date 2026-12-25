package es.dam.calculadora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import es.dam.comun.PantallaFicha

/* NO hace falta tocar este fichero. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { PantallaFicha("🟡 Nivel amarillo", ::sePuedePublicar) }
    }
}
