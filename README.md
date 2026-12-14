# CiberEnvíos - pruebas con Appium

Proyecto base para automatizar la app [CiberEnvíos](https://github.com/cibertec-courses/ciberenvios-app) con Serenity, Screenplay y Cucumber. Tiene la configuración, las dependencias y un escenario que solo abre la app.

## Antes de correrlo

Se necesita JDK 21, Maven, Appium con el driver `uiautomator2` y un emulador encendido con Android 8 o superior. El APK ya está en `src/test/resources/apps`, no hay que instalarlo a mano.

Revisa el nombre de tu emulador:

```bash
adb devices
```

Si no es `emulator-5554`, cambia `deviceName` en `serenity.conf`.

## Ejecución

En una terminal deja corriendo el servidor:

```bash
appium
```

Y en otra, desde la carpeta del proyecto:

```bash
mvn clean verify
```

Debe abrirse la app y pasar el escenario `@inicio`. Para correr un solo tag:

```bash
mvn clean verify "-Dcucumber.filter.tags=@inicio"
```

El reporte queda en `target/site/serenity/index.html`.

## Estructura

Todo está en `src/test/java`, en el paquete `pe.edu.cibertec.ciberenvios.screenplay`:

| Paquete | Contenido |
|---|---|
| `ui` | Localizadores de cada pantalla |
| `tasks` | Lo que hace el actor |
| `interactions` | `OcultarTeclado`, para cerrar el teclado después de escribir |
| `questions` | Lo que el actor lee de la pantalla |
| `stepdefinitions` | `Hooks` y los pasos de los features |
| `runners` | `CucumberTestSuite` |

Los features van en `src/test/resources/features`.

Los ids de las pantallas, los usuarios y los mensajes están en el README de la app. Appium borra los datos de la app al empezar cada escenario, así que siempre se parte del login con los envíos de prueba.

## Si algo falla

| Problema | Qué revisar |
|---|---|
| `Connection refused` en el puerto 4723 | El servidor de Appium no está corriendo |
| `Could not find a connected Android device` | El emulador está apagado o no sale en `adb devices` |
| `ANDROID_HOME` no encontrado | Falta la variable de entorno con la ruta del SDK |
| `Undefined step` | El texto del paso no es igual al de la anotación |
