<p align="center">
  <img src="docs/banner.svg" alt="Find Hub Companion" width="100%">
</p>

<p align="center">
  <a href="https://github.com/basecore/findhub-companion/releases/latest"><img src="https://img.shields.io/badge/Download-APK-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Download APK"></a>
</p>

<p align="center">
  <a href="https://github.com/basecore/findhub-companion/releases/latest"><img src="https://img.shields.io/github/v/release/basecore/findhub-companion?label=Release&color=0B57D0" alt="Release"></a>
  <a href="https://github.com/basecore/findhub-companion/actions/workflows/build-apk.yml"><img src="https://github.com/basecore/findhub-companion/actions/workflows/build-apk.yml/badge.svg" alt="Build"></a>
  <img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white" alt="Android 8.0+">
  <img src="https://img.shields.io/badge/Internet%20permission-none-2E7D32" alt="No Internet permission">
  <img src="https://img.shields.io/badge/Tracking-none-2E7D32" alt="No tracking">
  <img src="https://img.shields.io/badge/Languages-DE%20%7C%20EN%20%7C%20FR-0B57D0" alt="Languages DE EN FR">
  <img src="https://img.shields.io/github/last-commit/basecore/findhub-companion" alt="Last commit">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Google-Find%20Hub-4285F4?logo=google&logoColor=white" alt="Google Find Hub">
  <img src="https://img.shields.io/badge/Apple-Find%20My-000000?logo=apple&logoColor=white" alt="Apple Find My">
  <img src="https://img.shields.io/badge/Tracker-Chipolo%20LOOP-F5A623" alt="Chipolo LOOP">
  <img src="https://img.shields.io/badge/microG-friendly-6A1B9A" alt="microG friendly">
</p>

<p align="center">
  <a href="#de"><img src="https://img.shields.io/badge/Deutsch-springen-0B57D0?style=for-the-badge" alt="Deutsch"></a>
  <a href="#en"><img src="https://img.shields.io/badge/English-jump-0B57D0?style=for-the-badge" alt="English"></a>
  <a href="#fr"><img src="https://img.shields.io/badge/Fran%C3%A7ais-acc%C3%A9der-0B57D0?style=for-the-badge" alt="Français"></a>
</p>

<p align="center">
  <img src="docs/screen-start.svg" alt="Start" width="230">
  <img src="docs/screen-guide.svg" alt="Guide" width="230">
  <img src="docs/screen-main.svg" alt="Main" width="230">
</p>
<p align="center"><sub>Illustrationen der App-Oberflächen / illustrations of the app screens / illustrations de l’interface</sub></p>

---

<a id="de"></a>
## 🇩🇪 Deutsch

**Find Hub Companion** ist eine inoffizielle, datensparsame Android-App. Sie öffnet Googles Find Hub oder Apples iCloud „Geräte suchen“ im Browser deiner Wahl und führt dich bebildert durch die Einrichtung von Android-Geräten und Trackern wie dem Chipolo LOOP. Gedacht für Handys, auf denen die native Find-Hub-App nicht gut funktioniert, etwa mit microG. Sie ist kein Google- oder Apple-Produkt und kein eigenes Ortungsnetzwerk.

### Download und Installation

1. Öffne die [neueste Version](https://github.com/basecore/findhub-companion/releases/latest) und lade `findhub-companion-<Version>.apk` herunter.
2. Öffne die Datei. Android fragt gegebenenfalls, ob die Installation aus dieser Quelle erlaubt sein soll.
3. Optional: Prüfe die Datei mit `sha256sum -c SHA256SUMS.txt`.

Voraussetzung ist Android 8.0 oder neuer. Die APK wird von GitHub Actions gebaut ([BUILD.md](BUILD.md)). Ist im Repository kein Release-Schlüssel hinterlegt, ist sie debug-signiert; eine spätere, fest signierte Version lässt sich dann nicht darüber installieren, die App muss einmal deinstalliert werden.

### Funktionen

| | Funktion |
|---|---|
| 🧭 | Startauswahl **Google Find Hub** oder **Apple Wo ist?** mit Schritt-für-Schritt-Anleitung |
| 🔎 | Öffnet Find Hub oder iCloud im Browser-Tab deiner Wahl |
| 👤 | Google-Konto fest wählen: Konto vom Handy, E-Mail-Adresse oder Nummer |
| 📦 | Chipolo-App als optionaler Anleitungsschritt mit Zusatzfunktionen |
| 🌍 | Deutsch, English und Français, einstellbar |
| 🔒 | Keine Internetberechtigung, keine Analyse, keine Werbung, keine Berechtigungen |

### Die Start-Optionen erklärt

- **Anleitung beim Start zeigen:** Bei jedem Start der App erscheint zuerst die Auswahl „Google“ oder „Apple“ mit der Anleitung.
- **Find Hub bzw. iCloud beim App-Start öffnen:** Die App springt direkt auf die Webseite im Browser. Das passiert nur, wenn die Anleitung beim Start ausgeschaltet ist.
- Sind beide an, hat die Anleitung Vorrang. Sind beide aus, siehst du die Startseite der App mit dem Button zum Öffnen.

### Google-Konto

Die App kann nicht auslesen, welche Konten dein Browser angemeldet hat. Du wählst das Konto deshalb einmal: aus den Konten auf dem Handy (Android-Auswahl, ohne Berechtigung), per E-Mail-Adresse oder per Nummer. Mit E-Mail öffnet die App `google.com/android/find/?authuser=<E-Mail>`, mit Nummer `google.com/android/find/u/N/`. Der Parameter `authuser` ist bei Google nicht offiziell dokumentiert; ob er bei Find Hub zuverlässig greift, ist nicht bestätigt. Das Konto muss im Browser angemeldet sein. Zusätzlich speichert „Dieses Konto merken“ im Menü des Browser-Tabs die Nummer.

### Grenzen

- **Handy nur mit microG:** Ein solches Handy kann von Find Hub selbst nicht zuverlässig geortet werden und erscheint meist als „Gerät nicht erreichbar“. Tracker, die auf einem anderen Handy mit Google-Diensten eingerichtet wurden, funktionieren separat. Für das Handy selbst eignen sich die FMD-App (F-Droid) oder iodéOS Find My Device.
- **Google-Tracker:** Einmal mit einem Android-Handy mit Google-Diensten einrichten. Neue Standorte entstehen nur, wenn andere teilnehmende Android-Handys den Tracker erkennen.
- **Apple:** Die Einrichtung braucht einmal ein Apple-Gerät. `icloud.com/find` listet laut Apple Geräte wie iPhone, iPad, Mac, Apple Watch und AirPods; Tracker siehst du in der Wo-ist-App.
- Ein Chipolo LOOP arbeitet mit Apple **oder** Google, nicht mit beiden.
- Die App koppelt keine Tracker und ruft keine Standorte im Hintergrund ab.

### Datenschutz

Keine Internetberechtigung, kein eigener Server, keine Werbung, keine Analyse, keine Absturzberichte, Datensicherungen aus. Gespeichert werden nur Netzwerk, Google-Konto (E-Mail oder Nummer), Browser, Sprache und die Schalter. Passwörter, Anmeldetokens, Cookies und Standorte liest die App nie. Eine eingestellte E-Mail-Adresse geht als Teil der Webadresse an Google. Die Links zu GitHub und zur E-Mail öffnen erst, wenn du sie antippst. Details: [PRIVACY.md](PRIVACY.md).

### Symbole und Logos

Die App zeigt das Symbol der Google-Find-Hub-App, wenn sie installiert ist, sonst eigene neutrale Symbole. Offizielle Logos von Google oder Apple liegen nicht im Repository. Wer sie im Rahmen der Markenrichtlinien selbst nutzen will, legt `logo_google.png` und/oder `logo_apple.png` in `app/src/main/res/drawable-nodpi/`.

### Version und Kontakt

Die Version trägt das Erstellungsdatum (`JJJJ.MM.TT`) plus Build-Nummer, aktuell **2026.12.29**. Neue Releases entstehen, indem `release/VERSION` geändert wird; ein GitHub-Workflow baut die APK, setzt den Tag `v<Version>` und veröffentlicht sie. Entwickelt von **Sebastian Rößer** mit KI-Unterstützung. Kontakt: [basecore@gmx.de](mailto:basecore@gmx.de). Projekt: [github.com/basecore/findhub-companion](https://github.com/basecore/findhub-companion).

Inoffizielle App, nicht mit Google, Apple oder iodé verbunden und nicht von ihnen autorisiert.

<p align="right"><a href="#">↑ nach oben</a></p>

---

<a id="en"></a>
## 🇬🇧 English

**Find Hub Companion** is an unofficial, privacy-first Android app. It opens Google Find Hub or Apple iCloud Find Devices in the browser of your choice and guides you with illustrated steps through setting up Android devices and trackers such as the Chipolo LOOP. It is meant for phones where the native Find Hub app does not work well, for example with microG. It is not a Google or Apple product and not a tracking network of its own.

### Download and install

1. Open the [latest release](https://github.com/basecore/findhub-companion/releases/latest) and download `findhub-companion-<version>.apk`.
2. Open the file. Android may ask you to allow installing from this source.
3. Optional: verify the file with `sha256sum -c SHA256SUMS.txt`.

Requires Android 8.0 or newer. The APK is built by GitHub Actions ([BUILD.md](BUILD.md)). If no release key is stored in the repository, it is debug-signed; a later version signed with a permanent key cannot be installed over it, so the app has to be uninstalled once.

### Features

| | Feature |
|---|---|
| 🧭 | Start choice **Google Find Hub** or **Apple Find My** with a step-by-step guide |
| 🔎 | Opens Find Hub or iCloud in the browser tab of your choice |
| 👤 | Fix your Google account: account from the phone, email address or number |
| 📦 | Chipolo app as an optional guide step with extra features |
| 🌍 | Deutsch, English and Français, selectable |
| 🔒 | No Internet permission, no analytics, no ads, no permissions |

### The start options explained

- **Show setup guide at start:** Every time you open the app, it first shows the choice of Google or Apple with the guide.
- **Open Find Hub / iCloud at app start:** The app jumps straight to the website in your browser. This only happens when the guide at start is switched off.
- If both are on, the guide takes priority. If both are off, you see the app's home page with the button to open the service.

### Google account

The app cannot read which accounts your browser has signed in. You therefore choose the account once: from the accounts on the phone (Android picker, no permission), by email address or by number. With an email the app opens `google.com/android/find/?authuser=<email>`, with a number `google.com/android/find/u/N/`. Google does not officially document the `authuser` parameter; that it works reliably on Find Hub is not confirmed. The account must be signed in to your browser. In addition, "Remember this account" in the browser tab menu saves the number.

### Limits

- **Phone with microG only:** Such a phone cannot be reliably located by Find Hub itself and usually shows as "Device not reachable". Trackers set up on another phone with Google services work separately. To find the phone itself, use the FMD app (F-Droid) or iodéOS Find My Device.
- **Google trackers:** Set up once with an Android phone that has Google services. New locations appear only when other participating Android phones detect the tracker.
- **Apple:** Setup needs an Apple device once. According to Apple, `icloud.com/find` lists devices such as iPhone, iPad, Mac, Apple Watch and AirPods; trackers appear in the Find My app.
- A Chipolo LOOP works with Apple **or** Google, not both.
- The app does not pair trackers and does not fetch locations in the background.

### Privacy

No Internet permission, no own server, no ads, no analytics, no crash reports, backups off. Only the network, Google account (email or number), browser, language and the switches are stored. The app never reads passwords, login tokens, cookies or locations. An email address you set is sent to Google as part of the web address. The GitHub and email links open only when you tap them. Details: [PRIVACY.md](PRIVACY.md).

### Icons and logos

The app shows the icon of the Google Find Hub app if it is installed, otherwise its own neutral icons. Official Google or Apple logos are not in the repository. If you want to use them within the brand guidelines, put `logo_google.png` and/or `logo_apple.png` into `app/src/main/res/drawable-nodpi/`.

### Version and contact

The version carries the creation date (`YYYY.MM.DD`) plus a build number, currently **2026.12.29**. New releases are created by changing `release/VERSION`; a GitHub workflow builds the APK, sets the tag `v<version>` and publishes it. Developed by **Sebastian Rößer** with AI assistance. Contact: [basecore@gmx.de](mailto:basecore@gmx.de). Project: [github.com/basecore/findhub-companion](https://github.com/basecore/findhub-companion).

Unofficial app, not affiliated with or authorized by Google, Apple or iodé.

<p align="right"><a href="#">↑ top</a></p>

---

<a id="fr"></a>
## 🇫🇷 Français

**Find Hub Companion** est une application Android non officielle, respectueuse de la vie privée. Elle ouvre Google Find Hub ou Apple iCloud « Localiser » dans le navigateur de votre choix et vous guide, avec des images, dans la configuration d’appareils Android et de traceurs comme le Chipolo LOOP. Elle est pensée pour les téléphones où l’app Find Hub native fonctionne mal, par exemple avec microG. Ce n’est ni un produit Google ou Apple, ni un réseau de localisation propre.

### Téléchargement et installation

1. Ouvrez la [dernière version](https://github.com/basecore/findhub-companion/releases/latest) et téléchargez `findhub-companion-<version>.apk`.
2. Ouvrez le fichier. Android peut demander d’autoriser l’installation depuis cette source.
3. Facultatif : vérifiez le fichier avec `sha256sum -c SHA256SUMS.txt`.

Android 8.0 ou plus récent requis. L’APK est construit par GitHub Actions ([BUILD.md](BUILD.md)). Si aucune clé de publication n’est enregistrée dans le dépôt, elle est signée en debug ; une version ultérieure signée avec une clé permanente ne s’installera pas par-dessus, il faudra désinstaller l’app une fois.

### Fonctions

| | Fonction |
|---|---|
| 🧭 | Choix de départ **Google Find Hub** ou **Apple Localiser** avec guide étape par étape |
| 🔎 | Ouvre Find Hub ou iCloud dans l’onglet du navigateur de votre choix |
| 👤 | Fixer votre compte Google : compte du téléphone, adresse e-mail ou numéro |
| 📦 | App Chipolo comme étape facultative du guide, avec fonctions supplémentaires |
| 🌍 | Deutsch, English et Français, au choix |
| 🔒 | Aucune autorisation Internet, aucune analyse, aucune publicité, aucune autorisation |

### Les options de démarrage expliquées

- **Afficher le guide au démarrage :** À chaque ouverture, l’app montre d’abord le choix Google ou Apple avec le guide.
- **Ouvrir Find Hub / iCloud au démarrage :** L’app accède directement au site dans votre navigateur. Cela n’a lieu que si le guide au démarrage est désactivé.
- Si les deux sont activés, le guide est prioritaire. Si les deux sont désactivés, vous voyez la page d’accueil de l’app avec le bouton d’ouverture.

### Compte Google

L’app ne peut pas lire quels comptes votre navigateur a connectés. Vous choisissez donc le compte une fois : parmi les comptes du téléphone (sélecteur Android, sans autorisation), par adresse e-mail ou par numéro. Avec un e-mail, l’app ouvre `google.com/android/find/?authuser=<e-mail>`, avec un numéro `google.com/android/find/u/N/`. Google ne documente pas officiellement le paramètre `authuser` ; son bon fonctionnement sur Find Hub n’est pas confirmé. Le compte doit être connecté dans votre navigateur. En complément, « Mémoriser ce compte » dans le menu de l’onglet enregistre le numéro.

### Limites

- **Téléphone avec microG seul :** Find Hub ne peut pas localiser un tel téléphone de façon fiable ; il apparaît généralement comme « Appareil injoignable ». Les traceurs configurés sur un autre téléphone avec les services Google fonctionnent à part. Pour retrouver le téléphone lui-même, utilisez l’app FMD (F-Droid) ou iodéOS Find My Device.
- **Traceurs Google :** À configurer une fois avec un téléphone Android disposant des services Google. De nouveaux emplacements n’apparaissent que si d’autres téléphones Android participants détectent le traceur.
- **Apple :** La configuration exige une fois un appareil Apple. Selon Apple, `icloud.com/find` liste des appareils comme iPhone, iPad, Mac, Apple Watch et AirPods ; les traceurs apparaissent dans l’app Localiser.
- Un Chipolo LOOP fonctionne avec Apple **ou** Google, pas les deux.
- L’app n’associe pas de traceurs et ne récupère pas de positions en arrière-plan.

### Confidentialité

Aucune autorisation Internet, aucun serveur propre, aucune publicité, aucune analyse, aucun rapport de plantage, sauvegardes désactivées. Seuls le réseau, le compte Google (e-mail ou numéro), le navigateur, la langue et les interrupteurs sont enregistrés. L’app ne lit jamais mots de passe, jetons, cookies ni positions. Une adresse e-mail réglée est transmise à Google dans l’adresse web. Les liens GitHub et e-mail ne s’ouvrent que si vous les touchez. Détails : [PRIVACY.md](PRIVACY.md).

### Icônes et logos

L’app affiche l’icône de l’app Google Find Hub si elle est installée, sinon ses propres icônes neutres. Les logos officiels de Google ou Apple ne sont pas dans le dépôt. Pour les utiliser dans le respect des chartes de marque, placez `logo_google.png` et/ou `logo_apple.png` dans `app/src/main/res/drawable-nodpi/`.

### Version et contact

La version porte la date de création (`AAAA.MM.JJ`) plus un numéro de build, actuellement **2026.12.29**. Les nouvelles versions naissent en modifiant `release/VERSION` ; un workflow GitHub construit l’APK, pose le tag `v<version>` et la publie. Développé par **Sebastian Rößer** avec l’aide d’une IA. Contact : [basecore@gmx.de](mailto:basecore@gmx.de). Projet : [github.com/basecore/findhub-companion](https://github.com/basecore/findhub-companion).

Application non officielle, sans lien avec Google, Apple ou iodé et non autorisée par eux.

<p align="right"><a href="#">↑ haut</a></p>
