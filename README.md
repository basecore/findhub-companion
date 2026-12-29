# Find Hub Companion

## Deutsch

Inoffizielle Android-Begleit-App für Googles Find-Hub-Webversion. Sie richtet sich an Menschen, bei denen die native App nicht funktioniert, etwa auf Android ohne Google Play-Dienste. Sie ist kein Google-Produkt und kein eigenes Ortungsnetzwerk.

- Voraussetzungen: Android 8.0 oder neuer, Internet, ein kompatibler Browser und für die Webortung ein Google-Konto. Geräte und Tracker müssen bereits im Konto in Find Hub sichtbar sein.
- Find Hub öffnet sich im Browser; Karte, Klingeln und weitere Aktionen richten sich danach, was Google für das ausgewählte Gerät im Web unterstützt. Bei Bluetooth-Zubehör kann eine kompatible Verbindung in Reichweite nötig sein. Die APK kann keine Geräte oder Tracker koppeln, ein Handy ohne Find-Hub-Unterstützung nicht nachträglich ortbar machen und keine Standortmeldungen im Hintergrund abrufen.
- Die lokale Sucherinnerung funktioniert ohne Home Assistant und Firebase. Die APK enthält keine Google Play Services und speichert kein Google-Passwort. Das Google-Konto und seine Sitzung werden ausschließlich im Browser verwaltet.
- Test-APK und Bauanleitung: [BUILD.md](BUILD.md). Für eine allgemeine Veröffentlichung sind eine dauerhaft mit demselben Schlüssel signierte Release-APK, eine Lizenz und Tests auf Geräten mit und ohne Google Play-Dienste vorgesehen. Die derzeitige Test-APK ist kein öffentlicher Release.

## English

An unofficial Android companion for Google's Find Hub website, intended for phones where the native app does not work, including Android installations without Google Play services. This is not a Google product or an independent tracking network.

- Requires Android 8.0 or newer, internet access and a compatible browser. Web tracking also requires a Google Account with devices or tags already listed in Find Hub.
- Maps, ringing and other actions are provided by the official website and depend on what Google supports for the selected device. Bluetooth accessories may need a compatible device within range. This app cannot pair new tags, make an unsupported phone findable or retrieve location updates in the background.
- Local search reminders do not require Home Assistant or Firebase. The APK does not bundle Google Play services or collect Google passwords. Your browser manages the Google login session.
- See [BUILD.md](BUILD.md) for the test APK and build instructions. A consistently signed release APK, a license and compatibility testing are planned before public distribution. The current debug APK is not a public release.
