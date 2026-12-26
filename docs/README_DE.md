# Sidelo Installer

**Sidelo by TSun Studio** · Install. Manage. Control.

Based on InstallerX Revived.

[English](README.md) | [简体中文](README_CN.md) | [Español](README_ES.md) | [日本語](README_JA.md) | **Deutsch**

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0)
[![Latest Release](https://img.shields.io/github/v/release/SaeedX302/Sidelo-Installer?label=Stable)](https://github.com/SaeedX302/Sidelo-Installer/releases/latest)
[![Prerelease](https://img.shields.io/github/v/release/SaeedX302/Sidelo-Installer?include_prereleases&label=Beta)](https://github.com/SaeedX302/Sidelo-Installer/releases)
[![Issues](https://img.shields.io/badge/GitHub-Issues-blue)](https://github.com/SaeedX302/Sidelo-Installer/issues)

> Ein moderner und funktionaler Android-App-Installer. (Manche Vögel sind nicht dafür gemacht, eingesperrt zu werden, ihre Federn sind einfach zu hell.)

Du suchst nach einem besseren App-Installer? Probiere **Sidelo**.

Sidelo ist ein moderner Android-Paketinstaller und basiert auf InstallerX Revived und setzt das ursprüngliche [InstallerX](https://github.com/iamr0s/InstallerX)-Projekt fort.

Er soll eingeschränkte Stock- oder OEM-Installer durch eine klarere Oberfläche, breitere Paketunterstützung, konfigurierbare Installationsprofile und privilegierte Workflows über Shizuku, Root, Dhizuku oder den Systeminstaller-Modus ersetzen.

## Dokumentation

Das vollständige Benutzerhandbuch, Installationsanweisungen, erweiterte Optionen, Hinweise zur Systemintegration und die FAQ werden auf der [Dokumentationsseite](https://github.com/SaeedX302/Sidelo-Installer) gepflegt.

## Hauptfunktionen

- **Paketformate:** APK, APKS, APKM, XAPK, APKs in ZIP-Archiven und Batch-Installation von APKs.
- **Installationsabläufe:** Dialoginstallation, Hintergrundinstallation per Benachrichtigung, automatische Installation, stille Installation bei ausreichenden Rechten und Android-16+-Live-Activity-Fortschritt auf unterstützten Systemen.
- **Autorisierungsarten:**
  - **Root:** kann alle privilegierten Operationen ausführen, kann aber wegen des kalten Starts von `app_process` langsamer sein.
  - **Shizuku:** erhält je nach Aktivierungsart shell- oder rootähnliche Rechte und reagiert meist schneller als direkter Root-Zugriff.
  - **Dhizuku:** kann DevicePolicyManager-basierte Operationen wie das Fixieren des Standardinstallers und App-Installationen ausführen, ist aber bei anderen privilegierten Aufgaben eingeschränkt.
  - **None:** ist vollständig durch das System begrenzt, kann aber lautlos installieren, wenn Sidelo als Systeminstaller läuft.
- **Profile:** legen fest, wie Installations- und Deinstallationsanfragen verarbeitet werden, einschließlich Installationsmodus, Autorisierer-Override, Installer-/Requester-Metadaten, Zielbenutzer, DexOpt, automatischem Löschen, Split-Auswahl, Sperrlisten und Signaturrichtlinien.
- **Systemintegration:** Sidelo kann über die Statuskarte auf der Startseite als Standardinstaller fixiert, mit LSPosed-Modulen wie [InxLocker](https://github.com/Chimioo/InxLocker) verwendet oder von fortgeschrittenen Nutzern als Ersatz für den Systeminstaller installiert werden.
- **Moderne Oberfläche:** Material 3 Expressive und Miuix, Dunkelmodus, dynamische Farben, erweiterte Paletten, System-Icon-Packs, farbige Dialoge, Standardbenachrichtigungen, Live Activity und Xiaomi-HyperOS-ähnliche Island-Benachrichtigungen auf unterstützten Xiaomi-Geräten.
- **Sicherheitskontrollen:** Sperrlisten nach Paketname und SharedUID, Richtlinien für Signaturabweichungen und unbekannte Signaturen, Berechtigungsvorschau, Installationsflags und einmalige intelligente Vorschläge für ausgewählte Blockierungen.

## Unterstützte Android-Versionen

- **Vollständige Unterstützung:** Android SDK 34 - 37.0
- **Eingeschränkte Unterstützung:** Android SDK 26 - 33

Eingeschränkte Unterstützung bedeutet, dass Sidelo funktionieren kann, einige Funktionen jedoch wegen Android-Framework-, OEM- oder Autorisierer-Einschränkungen fehlen oder anders arbeiten können.

## Downloads

- **Stabile Versionen:** https://github.com/SaeedX302/Sidelo-Installer/releases/latest
- **Alpha-Builds:** https://github.com/SaeedX302/Sidelo-Installer/releases
- **CI-Builds:** https://github.com/SaeedX302/Sidelo-Installer/actions/workflows/auto-preview-dev.yml
- **Telegram-Kanal:** https://github.com/SaeedX302/Sidelo-Installer/issues

Wenn du Fehler meldest, reproduziere sie bitte nach Möglichkeit mit dem neuesten Alpha- oder CI-Build, da Probleme aus Stable möglicherweise bereits behoben wurden.

Sidelo wird jetzt als eine einzige APK veröffentlicht. Der Netzwerkzugriff wird über eine Einstellung in der App gesteuert. Der Dateiname der Veröffentlichung enthält nur zur Kompatibilität mit älteren In-App-Update-Clients weiterhin `online`; er kennzeichnet keine separate Build-Variante mehr.

## Build

Sidelo ist ein Android-Gradle-Projekt.

### Voraussetzungen

- **JDK 25** mit korrekt gesetztem `JAVA_HOME`.
- Android SDK / Android Studio mit den benötigten Plattformen und Build-Tools.
- GitHub-Packages-Zugangsdaten für die Snapshot-Abhängigkeit `miuix`.

### GitHub-Packages-Authentifizierung

GitHub Packages erfordert auch für öffentliche Pakete eine Authentifizierung. Füge deinen GitHub-Benutzernamen und ein klassisches personal access token mit dem Scope `read:packages` in deine globale Gradle-Properties-Datei ein:

- Linux / macOS: `~/.gradle/gradle.properties`
- Windows: `%USERPROFILE%\.gradle\gradle.properties`

```properties
gpr.user=YOUR_GITHUB_USERNAME
gpr.key=YOUR_PERSONAL_ACCESS_TOKEN
```

Committe diese Zugangsdaten nicht in dieses Repository.

### Build-Befehle

Lokaler Debug-Build:

```bash
./gradlew assembleUnstableDebug
```

PR-Testbuild mit separater App-ID:

```bash
./gradlew assemblePreviewDebug -PAPP_ID="com.rosan.installer.x.revived.test"
```

## Häufige Fragen

### Wo melde ich Fehler oder stelle Fragen?

Nutze [GitHub Issues](https://github.com/SaeedX302/Sidelo-Installer/issues) für reproduzierbare Bugs und konkrete Feature Requests. Gute Vorschläge sind ebenfalls willkommen. Nutze [GitHub Discussions](https://github.com/SaeedX302/Sidelo-Installer/discussions) oder den [Telegram-Kanal](https://github.com/SaeedX302/Sidelo-Installer/issues) für allgemeine Fragen und Kompatibilitätsdiskussionen.

Lies vor dem Öffnen eines Issues [CONTRIBUTING.md](../CONTRIBUTING.md), um die erforderlichen Logs und Reproduktionsdetails bereitzustellen.

### Sidelo lässt sich nicht als Standardinstaller fixieren

Einige OEM-Systeme kontrollieren den Standard-Paketinstaller sehr streng. Öffne die Seite des Standardinstallers über die Statuskarte auf der Startseite und versuche es dort. Wenn die ROM es weiterhin verhindert, nutze ein LSPosed-Modul wie [InxLocker](https://github.com/Chimioo/InxLocker).

### HyperOS meldet, dass System-App-Installationen einen gültigen Installer benötigen

Das ist eine OEM-Sicherheitsbeschränkung. Sidelo kann Installer-Metadaten über Profile deklarieren und verwendet unter HyperOS `com.android.shell` als Standard-Kompatibilitätsinstallerpaket. Dieser Workflow erfordert Shizuku oder Root; Dhizuku reicht nicht aus.

### Der Fortschritt der Benachrichtigungsinstallation bleibt hängen

Einige ROMs beschränken Hintergrunddienste sehr aggressiv. Setze Sidelo auf uneingeschränkte Hintergrund-/Akkunutzung, wenn die Benachrichtigungsinstallation hängen bleibt. Sidelo räumt seinen Vordergrunddienst kurz nach Abschluss der Installation auf.

### Wie ersetze ich den Systeminstaller?

Das ist ein risikoreicher Workflow für fortgeschrittene Nutzer. Kurz gesagt: Verwende Core Patch, um das APK zu überschreiben, flashe ein passendes Modul oder integriere das passende Paket in `super` / einen ROM-Build. Prüfe vor dem Flashen oder Packen Paketnamen, Mount-Pfad und Berechtigungsdatei deiner ROM.

Siehe die Anleitung zur Systemintegration: https://github.com/SaeedX302/Sidelo-Installerguide/system-integration

## Lokalisierung

Hilf mit, Sidelo auf [Weblate](https://hosted.weblate.org/engage/installerx-revived/) zu übersetzen.

[![Lokalisierungsstatus](https://hosted.weblate.org/widget/installerx-revived/strings/multi-auto.svg)](https://hosted.weblate.org/engage/installerx-revived/)

## Lizenz

Copyright (C) [iamr0s](https://github.com/iamr0s) and [InstallerX Revived Contributors](https://github.com/wxxsfxyzm/InstallerX-Revived/graphs/contributors)

Sidelo wird unter der [GNU General Public License v3](http://www.gnu.org/licenses/gpl-3.0) veröffentlicht.

Wenn du deine Arbeit auf Sidelo stützt, musst du die Open-Source-Lizenzbedingungen der konkret verwendeten Quellversion einhalten.

## Danksagungen

Dieses Projekt verwendet Code aus folgenden Projekten oder basiert auf deren Implementierung:

- [iamr0s/InstallerX](https://github.com/iamr0s/InstallerX)
- [tiann/KernelSU](https://github.com/tiann/KernelSU)
- [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku)
- [zacharee/InstallWithOptions](https://github.com/zacharee/InstallWithOptions)
- [vvb2060/PackageInstaller](https://github.com/vvb2060/PackageInstaller)
- [compose-miuix-ui/miuix](https://github.com/compose-miuix-ui/miuix)

## Star History

<a href="https://www.star-history.com/?repos=SaeedX302%2FSidelo-Installer&type=date&legend=top-left">
 <picture>
   <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/chart?repos=SaeedX302/Sidelo-Installer&type=date&theme=dark&legend=top-left&sealed_token=NIZn5WH0-dVDGHKTPTVKAke10T3j7OrdIZ6rTbhT4zwN5AyJhj5aJhc36MEg2ZD5FoBrDoxgF3jzozO8cpBCQoJ65WbUGZZestdrI42Rnv8QVdEvE9Jz-qfghs5RpT5BeRHLuDH2NLyDNypEg34_XaPsTDAkx6DZAl0bUc0tpa0C2xzKBPih_ELq-sP2" />
   <source media="(prefers-color-scheme: light)" srcset="https://api.star-history.com/chart?repos=SaeedX302/Sidelo-Installer&type=date&legend=top-left&sealed_token=NIZn5WH0-dVDGHKTPTVKAke10T3j7OrdIZ6rTbhT4zwN5AyJhj5aJhc36MEg2ZD5FoBrDoxgF3jzozO8cpBCQoJ65WbUGZZestdrI42Rnv8QVdEvE9Jz-qfghs5RpT5BeRHLuDH2NLyDNypEg34_XaPsTDAkx6DZAl0bUc0tpa0C2xzKBPih_ELq-sP2" />
   <img alt="Star History Chart" src="https://api.star-history.com/chart?repos=SaeedX302/Sidelo-Installer&type=date&legend=top-left&sealed_token=NIZn5WH0-dVDGHKTPTVKAke10T3j7OrdIZ6rTbhT4zwN5AyJhj5aJhc36MEg2ZD5FoBrDoxgF3jzozO8cpBCQoJ65WbUGZZestdrI42Rnv8QVdEvE9Jz-qfghs5RpT5BeRHLuDH2NLyDNypEg34_XaPsTDAkx6DZAl0bUc0tpa0C2xzKBPih_ELq-sP2" />
 </picture>
</a>
