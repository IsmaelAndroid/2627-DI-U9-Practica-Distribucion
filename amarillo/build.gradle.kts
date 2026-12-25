/* ═══════════════════════════════════════════════════════════════════
 *  🟡 NIVEL AMARILLO · Sigue los pasos                   (15 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Las mismas 5 cosas en una calculadora: la 1, la 2 y la 3 están aquí;
 *  la 4, en res/values-en/strings.xml; y la 5, en Control.kt.
 *  Ahora no tienes la solución, sino LOS PASOS para llegar a ella.
 *  Si te atascas, mira cómo quedó el mismo número en el nivel verde.
 *
 *  Después de cambiar este fichero, pulsa «Sync Now» y ejecuta «amarillo».
 */
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "es.dam.calculadora"
    compileSdk { version = release(37) }

    defaultConfig {
        applicationId = "es.dam.calculadora"
        minSdk = 28
        targetSdk = 37

        // ───────────────────────────────────────────────────────────
        //  🟡 1 · VERSIÓN
        //  PASOS:
        //    1. Sube versionCode al número siguiente. Va sin comillas.
        //    2. Cambia versionName a la 1.1. Va entre comillas.
        // ───────────────────────────────────────────────────────────
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        create("clase") {
            // ───────────────────────────────────────────────────────
            //  🟡 2 · FIRMA
            //  PASOS:
            //    1. Borra la línea de initWith.
            //    2. Escribe storeFile = y el fichero de la clave, que está en
            //       la carpeta del proyecto: rootProject.file("clave-clase.jks")
            //    3. En otra línea, storePassword = y la contraseña: clase123
            //    4. En otra, keyAlias = y el nombre de la clave: miapp
            //    5. En otra, keyPassword = y la misma contraseña.
            //    Los textos van entre comillas.
            // ───────────────────────────────────────────────────────
            initWith(getByName("debug"))
        }
    }

    buildTypes {
        release {
            // ───────────────────────────────────────────────────────
            //  🟡 3 · TAMAÑO
            //  PASOS:
            //    1. Cambia false por true: así se activa R8.
            //    2. En la línea de debajo, activa también isShrinkResources.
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
