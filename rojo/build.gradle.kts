/* ═══════════════════════════════════════════════════════════════════
 *  🔴 NIVEL ROJO · Escríbelo tú                          (20 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Los mismos 5 conceptos en una app de recetas, pero ahora solo tienes
 *  PISTAS. La 1, la 2 y la 3 están aquí; la 4, en
 *  res/values-en/strings.xml; y la 5, en Control.kt.
 *
 *  ✍️ Escribe el código a mano, letra a letra: sin copiar y pegar.
 *  Donde pone «borra esta línea», bórrala entera y escribe las tuyas.
 *
 *  Después de cambiar este fichero, pulsa «Sync Now» y ejecuta «rojo».
 */
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "es.dam.recetas"
    compileSdk { version = release(37) }

    defaultConfig {
        applicationId = "es.dam.recetas"
        minSdk = 28
        targetSdk = 37

        // ───────────────────────────────────────────────────────────
        //  🔴 1 · VERSIÓN
        //  La 1.0, con el código 1, ya está publicada. Esta es la siguiente.
        //  💡 PISTA: son dos líneas: una la mira la tienda y otra el usuario.
        //  💡 PISTA: una es un número y la otra es un texto.
        // ───────────────────────────────────────────────────────────
        // ✍️ escribe aquí tus dos líneas
    }

    signingConfigs {
        create("clase") {
            // ───────────────────────────────────────────────────────
            //  🔴 2 · FIRMA
            //  La clave está en clave-clase.jks, se llama miapp y las dos
            //  contraseñas son clase123.
            //  💡 PISTA: son cuatro datos: el fichero, su contraseña, el
            //           nombre de la clave y la contraseña de la clave.
            //  💡 PISTA: dos empiezan por store… y otros dos por key…
            // ───────────────────────────────────────────────────────
            initWith(getByName("debug")) // ✍️ borra esta línea
        }
    }

    buildTypes {
        release {
            // ───────────────────────────────────────────────────────
            //  🔴 3 · TAMAÑO
            //  💡 PISTA: hay que activar dos cosas: una quita el código que
            //           sobra y la otra, los recursos.
            //  💡 PISTA: las dos empiezan por is…
            // ───────────────────────────────────────────────────────
            // ✍️ escribe aquí tus dos líneas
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
