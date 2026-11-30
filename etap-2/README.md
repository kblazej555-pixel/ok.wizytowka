# Etap 2 — Moja klasa

## Opis
Prosta aplikacja Android napisana w Kotlinie z Jetpack Compose. Wyświetla nazwę szkoły, klasę, kierunek kształcenia i krótki opis.

## Wymagania
- Android Studio (aktualna stabilna wersja)
- Projekt utworzony z szablonu **Empty Activity** z Jetpack Compose
- Emulator Androida albo telefon z włączonym debugowaniem USB

## Jak uruchomić
1. Otwórz Android Studio i utwórz projekt **Empty Activity**.
2. Ustaw nazwę projektu na `MojaKlasa`, język `Kotlin`, a opcję Jetpack Compose pozostaw włączoną.
3. W projekcie otwórz `app/src/main/java/.../MainActivity.kt`.
4. Zastąp zawartość pliku kodem z tego repozytorium. Jeśli Android Studio wygenerowało inną linię `package`, zachowaj tę wygenerowaną linię i dopasuj ją do kodu.
5. Poczekaj na zakończenie synchronizacji Gradle.
6. Wybierz emulator z listy urządzeń i kliknij **Run ▶**. Możesz też podłączyć telefon przez USB, włączyć Opcje programistyczne i Debugowanie USB, a następnie wybrać go jako urządzenie.
7. Otwórz podgląd `MojaKlasaPreview` w edytorze, aby sprawdzić wygląd interfejsu.

## Elementy wymagane w zadaniu
- Co najmniej trzy elementy `Text`
- Własna funkcja `@Composable` z parametrem tekstowym: `InfoText(text: String)`
- `@Preview`
- `Column` i `Modifier.padding(...)`
- Różne rozmiary tekstu

## Zrzut ekranu
Po uruchomieniu aplikacji wykonaj zrzut ekranu emulatora/telefonu i zapisz go jako:

`etap-2/wyniki/mojaklasa.png`

W Android Emulatorze: użyj przycisku **Take screenshot** na pasku narzędzi emulatora. Następnie dodaj plik do repozytorium.

## Uwaga
Przykładowa nazwa szkoły, klasa i kierunek są do zmiany na własne dane.
