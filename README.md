# DI · 2.º DAM · Unidad 9 · Práctica: lista para publicar

**IES Rafael Alberti · Desarrollo de Interfaces · RA7**

Aquí hay tres apps pequeñas que todavía no se pueden publicar. Vas a prepararlas arreglando **las mismas 5 cosas en 3 niveles**, cada vez con menos ayuda. Dura **1 hora**.

📘 **Sigue la guía: [`GUIA.pdf`](GUIA.pdf).** Teoría: <https://revilofe.github.io/section6/u09/>

| Nivel | Carpeta | Qué te da el comentario | Tiempo |
|---|---|---|---|
| 🟢 Verde | `verde` (Linterna) | La solución: copia, pega y mira qué cambia | 10 min |
| 🟡 Amarillo | `amarillo` (Calculadora) | Los pasos para hacerlo | 15 min |
| 🔴 Rojo | `rojo` (Recetas) | Solo pistas: el código lo escribes tú a mano | 20 min |

En cada carpeta se tocan **tres ficheros**:

| Conceptos | Fichero |
|---|---|
| 1, 2 y 3 | `build.gradle.kts` |
| 4 | `src/main/res/values-en/strings.xml` |
| 5 | `Control.kt` |

## Los 5 conceptos

1. **Versión**: `versionCode` siempre sube; `versionName` lo ve el usuario.
2. **Firma**: se publica con tu clave, no con la de pruebas.
3. **Tamaño**: R8 quita lo que no se usa.
4. **Nombre en inglés**: los textos de cada idioma van en su carpeta.
5. **Control**: comprobar la app antes de publicarla.

Al abrir cada app, el **Comprobador** te dice cuáles tienes bien.

## Empezar

1. En esta página: **Code → Download ZIP**, y descomprímelo en una carpeta con la ruta corta (por ejemplo, `C:\DI`).
2. En Android Studio: **File → Open** y elige la carpeta descomprimida.
3. Espera a que termine de cargar, elige **verde** arriba y pulsa **Ejecutar**.

> La primera vez descarga librerías y puede tardar varios minutos. Ábrelo antes de empezar a contar la hora. El emulador tiene que ser Android 9 (API 28) o posterior.

## La clave de esta práctica

`clave-clase.jks` y su contraseña están aquí **solo para practicar**: no firmes con ella nada de verdad. En una app real, ni la clave ni la contraseña se suben a GitHub.

## Entrega

Un **PDF** en la tarea de Moodle, con la plantilla de siempre: [`ENTREGA.md`](ENTREGA.md). Nombre: `DI-U9-Apellido1-Nombre.pdf`.

Solo se valora **que la entregues**. Si algún punto no te sale, entrégala igual.
