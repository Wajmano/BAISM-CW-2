# BAISM-CW-2

Minimalna aplikacja Android (Kotlin) używana jako źródło kodu w pipeline CI/CD
na Bitrise (ćwiczenie BAISM, zadanie 2).

## Struktura
- `app/src/main/java/com/example/baismcw2/Calculator.kt` — czysta logika (testowalna).
- `app/src/main/java/com/example/baismcw2/MainActivity.kt` — minimalny ekran.
- `app/src/test/java/com/example/baismcw2/CalculatorTest.kt` — testy jednostkowe (JUnit).
- `bitrise.yml` — workflow `safe_build`.

## Lokalnie
```bash
./gradlew test            # testy jednostkowe
./gradlew assembleDebug   # build APK (app/build/outputs/apk/debug/)
```

## CI/CD (Bitrise, workflow `safe_build`)
1. Clone repo
2. Unit testy — fail CI jeśli test nie przejdzie
3. mobsfscan (SAST) — fail CI jeśli znajdzie podatność
4. Build APK (debug)
5. Deploy APK do bitrise.io

Trigger: Pull Request do brancha `main`.

## Jak specjalnie "zepsuć" build (run nr 2 w sprawozdaniu)
W `CalculatorTest.kt` zmień oczekiwaną wartość, np.:
```kotlin
assertEquals(99, Calculator.add(2, 3))  // celowo błędny test
```
PR do `main` z tą zmianą spowoduje fail na kroku Unit testy.
