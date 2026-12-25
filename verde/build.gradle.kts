/* ═══════════════════════════════════════════════════════════════════
 *  🟢 NIVEL VERDE · Copia, pega y mira qué cambia        (10 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Una linterna que todavía no se puede publicar. Le faltan 5 cosas:
 *  la 1, la 2 y la 3 están aquí; la 4, en res/values-en/strings.xml;
 *  y la 5, en Control.kt.
 *
 *    1. Lee qué falla y copia el código de la SOLUCIÓN (sin las barras //).
 *    2. Pégalo donde te dice y pulsa «Sync Now» arriba.
 *    3. Ejecuta el módulo «verde» y mira el Comprobador.
 */
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "es.dam.linterna"
    compileSdk { version = release(37) }

    defaultConfig {
        applicationId = "es.dam.linterna"
        minSdk = 28
        targetSdk = 37

        // ───────────────────────────────────────────────────────────
        //  🟢 1 · VERSIÓN
        //  QUÉ FALLA: la 1.0 ya está publicada. Con el mismo código, la
        //             tienda rechaza la app.
        //  LA REGLA:  versionCode lo mira la tienda y siempre sube.
        //             versionName lo ve el usuario.
        //
        //  ✅ SOLUCIÓN · cambia las dos líneas por estas:
        //
        //    versionCode = 2
        //    versionName = "1.1"
        // ───────────────────────────────────────────────────────────
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        create("clase") {
            // ───────────────────────────────────────────────────────
            //  🟢 2 · FIRMA
            //  QUÉ FALLA: está firmada con la clave de pruebas de Android.
            //  LA REGLA:  se publica con TU clave. Dice quién ha hecho la
            //             app, y solo se actualiza con la misma.
            //
            //  ✅ SOLUCIÓN · cambia la línea de initWith por estas cuatro:
            //
            //    storeFile = rootProject.file("clave-clase.jks")
            //    storePassword = "clase123"
            //    keyAlias = "miapp"
            //    keyPassword = "clase123"
            //
            //  Esta clave es solo para la práctica. En una app de verdad, ni
            //  la clave ni la contraseña se suben a GitHub.
            // ───────────────────────────────────────────────────────
            initWith(getByName("debug"))
        }
    }

    buildTypes {
        release {
            // ───────────────────────────────────────────────────────
            //  🟢 3 · TAMAÑO
            //  QUÉ FALLA: la app pesa muchísimo para lo poco que hace.
            //  LA REGLA:  R8 quita el código y los recursos que no se usan.
            //
            //  ✅ SOLUCIÓN · cambia la línea por estas dos:
            //
            //    isMinifyEnabled = true
            //    isShrinkResources = true
            // ───────────────────────────────────────────────────────
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
            signingConfig = signingConfigs.getByName("clase")
            isDefault = true // Android Studio usa esta variante al pulsar Ejecutar
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures { compose = true }
}

dependencies {
    implementation(project(":comun"))
}
