# Find Hub Companion

## Deutsch

Inoffizielle Android-App, die Googles Find Hub oder Apples iCloud „Geräte suchen“ direkt im Browser öffnet und beim Einrichten von Trackern anleitet. Gedacht für Handys, auf denen die native Find-Hub-App nicht gut funktioniert, etwa mit microG oder ohne Google Play-Dienste. Kein Google- oder Apple-Produkt und kein eigenes Ortungsnetzwerk.

### Funktionen

- Start-Assistent: Beim ersten Start wählst du „Google Find Hub“ oder „Apple Wo ist?“. Bei Google wählst du danach dein Google-Konto, dann folgt eine bebilderte Anleitung: Handy, Konto, Tracker koppeln, Chipolo-App (optional), Offline-Ortung, prüfen, hier nutzen. Apple: Apple-Gerät, Tracker hinzufügen, Extras, iCloud, ein Netzwerk zur Zeit. Die Anleitung lässt sich beim Start abschalten und jederzeit über „Einrichtungsanleitung“ öffnen.
- Google-Konto per E-Mail-Adresse: Du wählst ein Konto von diesem Handy (Android-Auswahl, ohne Berechtigung), gibst die Adresse ein oder wählst eine Nummer. Mit E-Mail öffnet die App `google.com/android/find/?authuser=<E-Mail>`, mit Nummer `google.com/android/find/u/N/`. Der Parameter `authuser` ist von Google nicht offiziell dokumentiert, funktioniert aber bei vielen Google-Diensten; das Konto muss im Browser angemeldet sein, sonst zeigt Google das Standardkonto. Ob er bei Find Hub zuverlässig greift, ist nicht bestätigt; sonst nutze die Nummer. Zusätzlich speichert „Dieses Konto merken“ im Menü des Browser-Tabs die Nummer.
- Sprache: Automatisch (System), Deutsch, English oder Français, einstellbar in den Optionen. Die App ist vollständig in diesen drei Sprachen; andere Systemsprachen fallen auf Englisch zurück.
- Öffnet das gewählte Netzwerk beim Start im Browser-Tab (abschaltbar): Google Find Hub oder `icloud.com/find`.
- Browserauswahl: Systemstandard oder ein installierter Browser.
- Modernes, helles Interface.
- Datenschutzseite, die zeigt, was gespeichert, nie gelesen und von Browser und Anbieter verarbeitet wird.
- Hinweis auf iodéOS „Find My Device“.

### Handy ohne Google-Dienste (nur microG)

Ein solches Handy kann von Find Hub selbst nicht zuverlässig geortet werden; es erscheint meist als „Gerät nicht erreichbar“. Nur Tracker, die auf einem anderen Handy mit Google-Diensten eingerichtet wurden, funktionieren separat. Diese App kann daran nichts ändern. Um das Handy selbst zu finden, eignen sich die FMD-App (F-Droid) oder iodéOS Find My Device.

### Symbole und Logos

Die App zeigt das Symbol der Google-Find-Hub-App, wenn diese auf dem Handy installiert ist. Sonst verwendet sie eigene neutrale Symbole. Offizielle Logos von Google oder Apple sind nicht im Repository enthalten. Wer sie selbst und im Rahmen der jeweiligen Markenrichtlinien einsetzen möchte, legt `logo_google.png` und/oder `logo_apple.png` in `app/src/main/res/drawable-nodpi/`; die App verwendet sie dann automatisch.

### Wichtige Grenzen

- Google: Tracker wie der Chipolo LOOP werden einmal mit einem Android-Handy mit Google-Diensten eingerichtet. Danach rufst du den Standort im Browser ab. Neue Standorte entstehen nur, wenn andere teilnehmende Android-Handys den Tracker erkennen.
- Apple: Die Einrichtung braucht einmal ein Apple-Gerät mit deiner Apple-ID. `icloud.com/find` listet laut Apple Geräte wie iPhone, iPad, Mac, Apple Watch, AirPods und Beats; Tracker siehst du in der Wo-ist-App auf einem Apple-Gerät.
- Ein Chipolo LOOP arbeitet mit Apple oder Google, nicht mit beiden.
- Die App koppelt keine Tracker und ruft keine Standorte im Hintergrund ab. Sie kann die im Browser angemeldeten Konten nicht auslesen; deshalb gibst du die Adresse selbst an.

### Datenschutz

- Keine Internetberechtigung, keine Werbung, keine Analyse, kein eigener Server, keine Absturzberichte.
- Gespeichert werden nur Netzwerk, Google-Konto (E-Mail oder Nummer), Browser, Sprache und die Schalter für Start und Anleitung. Datensicherungen sind abgeschaltet.
- Die App liest weder Passwörter, Anmeldetokens, Cookies, Standorte noch Tracker-Positionen und benötigt keine Berechtigungen. Nur wenn du „Dieses Konto merken“ tippst, liest sie einmalig die Seitenadresse und behält nur die Kontonummer.
- Nur https-Adressen; die Verschlüsselung übernimmt dein Browser. Die Teilen-Funktion des Tabs ist aus.
- Grenze: Google, Apple und dein Browser verarbeiten beim Aufruf unter anderem IP-Adresse, Kontositzung und Gerätedaten; eine eingestellte E-Mail-Adresse geht als Teil der Webadresse an Google. Details: [PRIVACY.md](PRIVACY.md).

### iodéOS Find My Device

iodé bietet ab iodéOS 7.9 Beta für Premium-Abonnenten ein eigenes Find My Device an. Laut iodé wird der Standort auf dem Handy Ende-zu-Ende verschlüsselt. Es ist ein separater Dienst: Diese App verlinkt nur den [iodé-Beitrag](https://blog.iode.tech/find-my-device-find-your-phone-keep-your-privacy/).

### Installation und Bau

Android 8.0 oder neuer, Internet und ein Browser. Test-APK über GitHub Actions: [BUILD.md](BUILD.md). Die Test-APK ist debug-signiert; für eine öffentliche Version sind ein fester Release-Schlüssel, eine Lizenz und Tests auf Geräten mit und ohne Google Play-Dienste vorgesehen.

## English

Unofficial Android app that opens Google Find Hub or Apple iCloud Find Devices directly in your browser and guides you through setting up trackers. It is meant for phones where the native Find Hub app does not work well, for example with microG or without Google Play services. Not a Google or Apple product and not an independent tracking network.

### Features

- Setup assistant: at first start you choose Google Find Hub or Apple Find My. For Google you then choose your Google account, followed by an illustrated guide: phone, account, pairing the tracker, Chipolo app (optional), offline finding, checking, using it here. Apple: Apple device, adding the tracker, extras, iCloud, one network at a time. You can turn the guide off at start and open it any time via Setup guide.
- Google account by email address: choose an account from this phone (Android picker, no permission), enter the address, or pick a number. With an email the app opens `google.com/android/find/?authuser=<email>`, with a number `google.com/android/find/u/N/`. Google does not officially document the `authuser` parameter, but it works on many Google services; the account must be signed in to your browser, otherwise Google shows the default account. That it works reliably on Find Hub is not confirmed; if not, use the number. In addition, "Remember this account" in the browser tab menu saves the number.
- Language: Automatic (system), Deutsch, English or Français, selectable in the options. The app is fully translated into these three languages; other system languages fall back to English.
- Opens the chosen network at start in a browser tab (can be turned off): Google Find Hub or `icloud.com/find`.
- Browser choice: system default or an installed browser.
- Modern, light interface.
- Privacy screen showing what is stored, never read, and processed by the browser and the provider.
- Pointer to iodeOS Find My Device.

### Phone without Google services (microG only)

Such a phone cannot be reliably located by Find Hub itself; it usually shows as "Device not reachable". Only trackers set up on another phone with Google services work separately. This app cannot change that. To find the phone itself, use the FMD app (F-Droid) or iodeOS Find My Device.

### Icons and logos

The app shows the icon of the Google Find Hub app if it is installed on the phone. Otherwise it uses its own neutral icons. Official Google or Apple logos are not part of the repository. If you want to use them yourself and within the respective brand guidelines, put `logo_google.png` and/or `logo_apple.png` into `app/src/main/res/drawable-nodpi/`; the app then uses them automatically.

### Important limits

- Google: trackers such as the Chipolo LOOP are set up once with an Android phone that has Google services. Afterwards you look up the location in the browser. New locations appear only when other participating Android phones detect the tracker.
- Apple: setup needs an Apple device once, signed in with your Apple Account. According to Apple, `icloud.com/find` lists devices such as iPhone, iPad, Mac, Apple Watch, AirPods and Beats; trackers appear in the Find My app on an Apple device.
- A Chipolo LOOP works with Apple or Google, not both.
- The app does not pair trackers and does not fetch locations in the background. It cannot read which accounts are signed in to your browser, so you provide the address yourself.

### Privacy

- No Internet permission, no ads, no analytics, no own server, no crash reporting.
- Only the network, Google account (email or number), browser, language and the start and guide switches are stored. Backups are disabled.
- The app reads no passwords, login tokens, cookies, locations or tracker positions and needs no permissions. Only when you tap "Remember this account" does it read the page address once and keep just the account number.
- https addresses only; your browser handles encryption. The tab share function is off.
- Limit: Google, Apple and your browser process data such as IP address, account session and device data when you open the page; an email address you set is sent to Google as part of the web address. Details: [PRIVACY.md](PRIVACY.md).

### iodeOS Find My Device

From iodeOS 7.9 beta, iode offers its own Find My Device for Premium subscribers. According to iode, the location is encrypted end to end on the phone. It is a separate service: this app only links the [iode article](https://blog.iode.tech/find-my-device-find-your-phone-keep-your-privacy/).

### Install and build

Android 8.0 or newer, internet access and a browser. Get the test APK from GitHub Actions: [BUILD.md](BUILD.md). The test APK is debug-signed; a public release needs a permanent release key, a license and testing on devices with and without Google Play services.
