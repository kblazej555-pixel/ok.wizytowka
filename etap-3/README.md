# Etap 3 — Obrazy i Compose Basics

## Zawartość
- Główny ekran „Moje zainteresowania”
- Grafika w `app/src/main/res/drawable/coding_desk.png`
- `Text`, `Image`, `Modifier`, `Column`, `Row`
- Trzy ćwiczenia w pakiecie `com.example.etap3.cwiczenia`:
  - Compose Article
  - Task Manager
  - Compose Quadrant

## Uruchomienie
1. Otwórz folder `etap-3` w Android Studio (Open).
2. Poczekaj na synchronizację Gradle.
3. Uruchom emulator lub podłącz telefon.
4. Wybierz urządzenie i kliknij Run ▶.

## Podgląd ćwiczeń
Ćwiczenia są zapisane jako oddzielne funkcje Composable w:
`app/src/main/java/com/example/etap3/cwiczenia/`

Aby wyświetlić konkretne ćwiczenie, tymczasowo zmień wywołanie `InterestsScreen()` w `MainActivity.kt` na:
- `ComposeArticleExercise()`
- `TaskManagerExercise()`
- `ComposeQuadrantExercise()`

Dodaj import funkcji, np. `import com.example.etap3.cwiczenia.ComposeArticleExercise`, dla wybranego ćwiczenia. Po sprawdzeniu przywróć `InterestsScreen()` jako ekran startowy.

## Zrzut ekranu
Po uruchomieniu głównego ekranu wykonaj zrzut i zapisz jako:
`etap-3/wyniki/moje-zainteresowania.png`

## Źródła i zgodność z ćwiczeniem
Practice: Compose Basics — oficjalne instrukcje i wymagania:
https://developer.android.com/codelabs/basic-android-kotlin-compose-composables-practice-problems

Grafika jest dołączonym lokalnym zasobem aplikacji. Zainteresowania i umiejętności są przykładowe i można je zmienić.
