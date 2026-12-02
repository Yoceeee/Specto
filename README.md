# Specto

A **Specto** egy Androidra készült média-követő/felfedező alkalmazás, amely a szakdolgozati projektemként készült. Célja, hogy a felhasználók egy letisztult felületen követhessék nyomon a megtekintett filmeket és sorozatokat.

## Főbb funkciók
* Média keresése és hozzáadása a személyes listához.
* Kedvencek és megtekintett tartalmak egyszerű kezelése.
* Felhasználói adatok szinkronizálása a felhővel.

## Képernyőképek
<table>
  <tr>
    <td><img src="https://github.com/user-attachments/assets/15e6cbc0-9169-481d-a4b0-00b7ddc5aa77" width="250" alt="Képernyőkép 1"></td>
    <td><img src="https://github.com/user-attachments/assets/32d03672-650d-4e7c-8d55-1d8d51d08ed5" width="250" alt="Képernyőkép 2"></td>
    <td><img src="https://github.com/user-attachments/assets/31868ea2-1be8-454c-87cf-684d84b6bce1" width="250" alt="Képernyőkép 3"></td>
  </tr>
  <tr>
    <td><img src="https://github.com/user-attachments/assets/95a5b65b-1fef-4187-890b-e63db8fcb69b" width="250" alt="Képernyőkép 4"></td>
    <td><img src="https://github.com/user-attachments/assets/ab71eb86-a10b-450f-b494-7c95ffc9e655" width="250" alt="Képernyőkép 5"></td>
    <td><img src="https://github.com/user-attachments/assets/e8140189-cab9-4421-adc1-e11e6d205430" width="250" alt="Képernyőkép 6"></td>
  </tr>
</table>


## Telepítés (kipróbálás)

Az alkalmazás kipróbálásához kövesd az alábbi lépéseket:

1. Látogass el a projekt [Releases](../../releases/latest) oldalára.
2. Töltsd le a legújabb **`.apk`** fájlt az *Assets* rész alól.
3. Nyisd meg a letöltött fájlt az Androidos eszközödön.
4. A biztonsági figyelmeztetésnél engedélyezd az *"Ismeretlen forrásokból"* származó alkalmazások telepítését.
5. Telepítsd, és már használhatod is!

## Fejlesztői környezet beállítása

### Követelmények
* **Android Studio** (a legújabb stabil verzió)
* **JDK 17** (az Android Studio beépített JDK-ja megfelel)
* Android SDK 35 (targetSdk), minimum Android 8.0 (API 26)

### 1. Firebase konfiguráció (`google-services.json`)
A Google-bejelentkezés és a felhőszinkron Firebase-t használ. A konfigurációs fájlt nem tartalmazza a repó, mert titkos adatokat tartalmaz.

1. A [Firebase Console](https://console.firebase.google.com/) projektjében nyisd meg a **Project settings** oldalt.
2. Az Android appnál (csomagnév: `com.example.tvandmovies`) töltsd le a **google-services.json** fájlt.
3. Másold a fájlt ide: `app/google-services.json`

A fájl a `.gitignore`-ban van, így nem kerül be a verziókezelésbe.

### 2. TMDb API-kulcs (`local.properties`)
A filmek és sorozatok adatait a [TMDb](https://www.themoviedb.org/) API szolgáltatja. Regisztrálj, majd a fiókod **Settings → API** oldalán kérj egy **API Key (v3 auth)** kulcsot.

Vedd fel a kulcsot a projekt gyökerében lévő `local.properties` fájlba:

```properties
TMDB_API_KEY=ide_jön_a_kulcs
```

Ha a kulcs hiányzik vagy hibás, az app fordul, de a lista üres marad, mert a TMDb 401-es hibát ad.

### 3. Debug keystore
A repóban található `app/specto-debug.keystore` a debug build aláírására szolgál. Ennek célja, hogy a Firebase-ben regisztrált SHA-1 ujjlenyomat minden fejlesztői gépen és a CI-ban ugyanaz legyen, így a Google-bejelentkezés működik. **Ez a kulcs csak fejlesztéshez való**, éles kiadáshoz külön kulcsot kell használni, amelyet nem szabad verziókezelésbe tenni.

### 4. Build és tesztek
```bash
./gradlew assembleDebug          # debug APK fordítása
./gradlew testDebugUnitTest      # unit tesztek futtatása
```

Windowsban a `./gradlew` helyett `gradlew.bat` használandó.

## Használt technológiák
* **Nyelv:** Java 
* **Adatbázis:** Room (lokális adattárolás) és Firebase (felhő szinkronizáció)
* **Architektúra:** MVVM 
