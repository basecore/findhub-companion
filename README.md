# Find Hub Companion

## Deutsch

Inoffizielle Android-App, die Googles Find-Hub-Webversion direkt öffnet. Sie ist für Handys gedacht, auf denen die native App „Mein Gerät finden“ nicht gut funktioniert, etwa mit microG oder ohne Google Play-Dienste. Sie ist kein Google-Produkt und kein eigenes Ortungsnetzwerk.

### Funktionen

- Öffnet beim Start sofort `android.com/find` in einem Browser-Tab. Das lässt sich in der App abschalten.
- Modernes, helles Interface im Stil von Find Hub, auf Deutsch und Englisch (folgt der Systemsprache).
- Eine Datenschutzseite zeigt, was die App speichert, was sie nie liest und was Browser und Google verarbeiten.
- Hinweis auf iodéOS „Find My Device“. Die Erinnerungsfunktion wurde entfernt.

### Datenschutz

- Keine Internetberechtigung, keine Werbung, keine Analyse, kein eigener Server und keine Absturzberichte.
- Gespeichert wird nur eine Einstellung: ob Find Hub beim Start geöffnet wird. Datensicherungen sind abgeschaltet.
- Die App liest weder Passwort, Anmeldetokens, Cookies, Standorte noch Tracker-Positionen. Sie benötigt keine Berechtigungen.
- Unverschlüsselter Datenverkehr ist abgeschaltet; die App öffnet nur https-Adressen, die dein Browser verschlüsselt. Die Teilen-Funktion des Tabs ist aus.
- Grenze: Google und dein Browser verarbeiten beim Aufruf unter anderem IP-Adresse, Kontositzung und Gerätedaten. Die App macht das weder anonym noch unabhängig von Google. Details: [PRIVACY.md](PRIVACY.md).

### Grenzen

Anmeldung, Karte, Klingeln und weitere Aktionen kommen von der Google-Webseite und hängen davon ab, was Google für das Gerät im Web unterstützt. Die App kann keine Tracker koppeln, ein nicht unterstütztes Handy nicht ortbar machen und keine Standorte im Hintergrund abrufen.

### iodéOS Find My Device

iodé bietet ab iodéOS 7.9 Beta für Premium-Abonnenten ein eigenes Find My Device an. Laut iodé wird der Standort auf dem Handy verschlüsselt (Ende-zu-Ende) und die Freigabe erfordert die Zustimmung auf dem verfolgten Gerät. Es ist ein separater Dienst: Diese App verlinkt nur den [iodé-Beitrag](https://blog.iode.tech/find-my-device-find-your-phone-keep-your-privacy/) und kann ihn nicht starten oder steuern.

### Installation und Bau

Anforderungen: Android 8.0 oder neuer, Internet und ein Browser. Test-APK über GitHub Actions: [BUILD.md](BUILD.md). Die Test-APK ist debug-signiert; für eine öffentliche Version sind ein fester Release-Schlüssel, eine Lizenz und Tests auf Geräten mit und ohne Google Play-Dienste vorgesehen.

## English

Unofficial Android app that opens Google's Find Hub website directly. It is meant for phones where the native Find Hub app does not work well, for example with microG or without Google Play services. It is not a Google product or an independent tracking network.

### Features

- Opens `android.com/find` in a browser tab right at start. You can turn this off in the app.
- Modern, light interface in the style of Find Hub, in English and German (follows the system language).
- A privacy screen lists what the app stores, what it never reads and what the browser and Google process.
- Pointer to iodeOS Find My Device. The reminder feature has been removed.

### Privacy

- No Internet permission, no ads, no analytics, no own server and no crash reporting.
- Only one setting is stored: whether Find Hub opens at start. Backups are disabled.
- The app reads no password, login tokens, cookies, device locations or tracker positions. It requests no permissions.
- Cleartext traffic is disabled; the app opens https addresses only, which your browser encrypts. The tab share function is off.
- Limit: Google and your browser process data such as IP address, account session and device data when you open the page. The app neither anonymizes this nor removes the dependence on Google. Details: [PRIVACY.md](PRIVACY.md).

### Limits

Sign-in, map, ringing and other actions come from Google's website and depend on what Google supports for the device on the web. The app cannot pair trackers, make an unsupported phone findable or fetch locations in the background.

### iodeOS Find My Device

From iodeOS 7.9 beta, iode offers its own Find My Device for Premium subscribers. According to iode, the location is encrypted on the phone (end to end) and sharing requires consent on the tracked device. It is a separate service: this app only links the [iode article](https://blog.iode.tech/find-my-device-find-your-phone-keep-your-privacy/) and cannot start or control it.

### Install and build

Requires Android 8.0 or newer, internet access and a browser. Get the test APK from GitHub Actions: [BUILD.md](BUILD.md). The test APK is debug-signed; a public release needs a permanent release key, a license and testing on devices with and without Google Play services.
