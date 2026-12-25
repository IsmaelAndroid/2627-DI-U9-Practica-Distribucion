package es.dam.comun

import android.content.Context
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.io.File
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate
import java.util.Locale

/*
 * La app se examina a sí misma: versión, firma, tamaño y nombre.
 * NO hace falta tocar este fichero.
 */

/** Lo que la app instalada sabe de sí misma. */
data class MiApp(
    val nombre: String,
    val nombreIngles: String,
    val versionCode: Long,
    val versionName: String,
    val firmante: String,
    val esDepuracion: Boolean,
    val kb: Long,
)

private fun nombreEn(contexto: Context, idioma: String): String {
    val ajustes = Configuration(contexto.resources.configuration).apply { setLocale(Locale.forLanguageTag(idioma)) }
    return contexto.createConfigurationContext(ajustes).getString(contexto.applicationInfo.labelRes)
}

private fun leer(contexto: Context): MiApp {
    val info = contexto.packageManager.getPackageInfo(contexto.packageName, PackageManager.GET_SIGNING_CERTIFICATES)
    val firma = info.signingInfo!!.apkContentsSigners.first().toByteArray()
    val certificado = CertificateFactory.getInstance("X.509").generateCertificate(firma.inputStream()) as X509Certificate
    return MiApp(
        nombre = nombreEn(contexto, "es"),
        nombreIngles = nombreEn(contexto, "en"),
        versionCode = info.longVersionCode,
        versionName = info.versionName.orEmpty(),
        firmante = certificado.subjectX500Principal.name.substringAfter("CN=").substringBefore(","),
        esDepuracion = contexto.applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE != 0,
        kb = File(contexto.applicationInfo.sourceDir).length() / 1024,
    )
}

private data class Resultado(val nombre: String, val bien: Boolean, val detalle: String)

private fun revisar(app: MiApp, sePuedePublicar: (MiApp) -> Boolean): List<Resultado> {
    // Tres apps de mentira para probar tu control: solo la primera se puede publicar
    val buena = app.copy(firmante = "Alumno DAM", esDepuracion = false)
    val depuracion = buena.copy(esDepuracion = true)
    val malFirmada = buena.copy(firmante = "Android Debug")
    return listOf(
        Resultado("1 · Versión", app.versionCode > 1 && app.versionName !in listOf("", "1.0"),
            "ya se publicó la 1.0 con el código 1: hay que subir los dos"),
        Resultado("2 · Firma", app.firmante != "Android Debug", "está firmada con la clave de pruebas"),
        Resultado("3 · Tamaño", app.kb < 5 * 1024, "pesa ${app.kb} KB y tiene que bajar de 5120"),
        Resultado("4 · Nombre en inglés", app.nombreIngles.isNotBlank() && app.nombreIngles != app.nombre,
            "en un móvil en inglés sale «${app.nombreIngles}»"),
        Resultado("5 · Control", sePuedePublicar(buena) && !sePuedePublicar(depuracion) && !sePuedePublicar(malFirmada),
            when {
                sePuedePublicar(depuracion) -> "deja pasar una app de depuración"
                sePuedePublicar(malFirmada) -> "deja pasar una app con la clave de pruebas"
                else -> "no deja pasar una app que está bien"
            }),
    )
}

@Composable
fun PantallaFicha(nivel: String, sePuedePublicar: (MiApp) -> Boolean) {
    val contexto = LocalContext.current
    val app = remember { leer(contexto) }
    val resultados = remember { revisar(app, sePuedePublicar) }
    MaterialTheme {
        Surface(Modifier.fillMaxSize()) {
            Column(
                Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(nivel, style = MaterialTheme.typography.headlineSmall)
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Comprobador: ${resultados.count { it.bien }} de 5", style = MaterialTheme.typography.titleMedium)
                        resultados.forEach {
                            Text((if (it.bien) "✅ " else "❌ ") + it.nombre)
                            if (!it.bien) Text(it.detalle, Modifier.padding(start = 26.dp), style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
                OutlinedCard(Modifier.fillMaxWidth(), colors = CardDefaults.outlinedCardColors(containerColor = Color.White)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Lo que la app sabe de sí misma", style = MaterialTheme.typography.titleMedium)
                        Dato("Nombre", app.nombre)
                        Dato("Nombre en inglés", app.nombreIngles)
                        Dato("Versión (la ve el usuario)", app.versionName.ifEmpty { "sin poner" })
                        Dato("Código (lo mira la tienda)", "${app.versionCode}")
                        Dato("Firmada por", app.firmante)
                        Dato("Tipo", if (app.esDepuracion) "debug" else "release")
                        Dato("Tamaño", "${app.kb} KB")
                        HorizontalDivider()
                        Dato("¿Se puede publicar?", if (sePuedePublicar(app)) "SÍ" else "NO")
                    }
                }
            }
        }
    }
}

@Composable
private fun Dato(nombre: String, valor: String) {
    Row(Modifier.fillMaxWidth()) {
        Text(nombre, Modifier.weight(1f))
        Text(valor, style = MaterialTheme.typography.titleSmall)
    }
}
