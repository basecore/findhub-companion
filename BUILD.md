# Find Hub Companion 0.1.0

Inoffizielle Android-Begleit-App. Die Karte und Geräteaktionen wie Ton abspielen stammen aus der offiziellen Find-Hub-Webseite und hängen von deren Unterstützung für das jeweilige Gerät ab. Anmeldung und Sitzung bleiben im Browser. Die APK speichert keine Google-Zugangsdaten, fragt keine Standorte im Hintergrund ab und koppelt keine Tracker.

Die optionale 30-Minuten-Sucherinnerung funktioniert ohne Home Assistant und ohne Firebase. Ein erneutes Planen ersetzt die vorherige Erinnerung. Android kann die Ausführung verzögern; nach einem Neustart wird die Erinnerung nicht wiederhergestellt.

## Test-APK

Auf GitHub unter Actions → Android APK den erfolgreichen Lauf wählen und das Artefakt `findhub-companion-debug` laden. Das ZIP enthält die Debug-APK und eine SHA-256-Prüfsumme. Die Test-APK ist debug-signiert; unabhängig gebaute Artefakte können unterschiedliche Schlüssel verwenden und sich dann nicht direkt übereinander installieren.

Lokal: JDK 17, Gradle 8.9 und Android SDK 35 mit Build Tools 34.0.0. Build: `gradle :app:assembleDebug`.
