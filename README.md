# NorthwindApp
# Northwind Android App

Eine einfache Android-App zur Anzeige von Kundendaten aus der Northwind-Beispieldatenbank. Die Anwendung basiert auf Java, SQLite und AndroidX.

Beim ersten Start wird die SQLite-Datenbank `northwind.db` aus `app/src/main/assets/` in den lokalen App-Datenbereich kopiert.

## Funktionen

- **Bericht 1:** Kunden werden nach Telefonnummer sortiert angezeigt.
- **Bericht 2:** Kunden ohne Faxnummer oder mit leerem Faxfeld werden angezeigt.
- **Suche:** Kunden können über eine kommaseparierte Liste von Ländern gefiltert werden, zum Beispiel `UK, USA, Canada`.
- Die Ergebnisse werden mit Kontaktdaten und Trennlinien in einer scrollbaren Ansicht dargestellt.

## Projektstruktur

- `app/src/main/java/com/example/amna_northwindapp/MainActivity.java`
  - Benutzeroberfläche und Button-Steuerung
- `app/src/main/java/com/example/amna_northwindapp/DatabaseHelper.java`
  - Kopiert die Datenbank beim ersten Start
  - Enthält die SQLite-Abfragen für die drei Funktionen
- `app/src/main/res/layout/activity_main.xml`
  - Layout mit Suchfeld, Aktionsschaltflächen und Ergebnisbereich
- `app/src/main/assets/northwind.db`
  - Enthält die Northwind-Datenbank

## Voraussetzungen

- Android Studio
- JDK 11 oder neuer
- Android-SDK mit Compile/Target SDK 36
- Android-Gerät oder Emulator mit mindestens API 24

## Installation und Start

1. Projektordner in Android Studio öffnen.
2. Android Studio synchronisiert die Gradle-Abhängigkeiten.
3. Ein Android-Gerät verbinden oder einen Emulator starten.
4. Die App über **Run** starten.

Alternativ kann die Debug-Version über das Terminal gebaut werden:

```powershell
.\gradlew.bat assembleDebug
```

Die erzeugte APK befindet sich anschließend unter:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Verwendung

### Bericht 1

Nach dem Start wird automatisch der erste Bericht angezeigt. Über **Bericht 1** kann er erneut geladen werden.

Die Abfrage sortiert die Felder `ContactName`, `CompanyName`, `ContactTitle` und `Phone` nach `Phone`.

### Bericht 2

Über **Kein Fax** werden Kunden mit `Fax IS NULL` oder einem leeren Faxfeld angezeigt.

### Länder-Suche

1. Länder durch Kommata getrennt in das Eingabefeld schreiben.
2. Über **Suche** die Abfrage starten.

Beispiel:

```text
UK, USA, Canada
```

Die Suche verwendet die Felder `ContactName`, `CompanyName`, `City` und `Country` aus der Tabelle `Customers`.

## Technik

- Sprache: Java 11
- Datenbank: SQLite
- Minimum Android API: 24
- Target/Compile SDK: 36
- AndroidX AppCompat
- Material Components
- Gradle Kotlin DSL

## Tests

Das Projekt enthält Standard-Testklassen für JUnit und Android Instrumentation. Die Tests können in Android Studio oder über Gradle ausgeführt werden:

```powershell
.\gradlew.bat test
.\gradlew.bat connectedAndroidTest
```
