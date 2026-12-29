# Build

## Deutsch

Version 0.2.0. Auf GitHub unter Actions → Android APK den erfolgreichen Lauf wählen und das Artefakt `findhub-companion-debug` laden. Das ZIP enthält die Debug-APK und eine SHA-256-Prüfsumme. Die APK ist debug-signiert; unabhängig gebaute Artefakte können unterschiedliche Schlüssel verwenden und sich dann nicht übereinander installieren lassen.

Lokal: JDK 17, Gradle 8.9, Android SDK 35 mit Build Tools 34.0.0. Befehl: `gradle :app:assembleDebug`.

## English

Version 0.2.0. On GitHub open Actions → Android APK, pick a successful run and download the `findhub-companion-debug` artifact. The ZIP contains the debug APK and a SHA-256 checksum. The APK is debug-signed; independently built artifacts may use different keys and then cannot be installed over each other.

Local build: JDK 17, Gradle 8.9, Android SDK 35 with build tools 34.0.0. Command: `gradle :app:assembleDebug`.
