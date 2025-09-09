# SmartBank JavaFX App

Desktop banking application built for INSY 4305 — JavaFX UI with Savings and Credit accounts, OOP design, custom exceptions, and transaction history.

## Class Files (included)
- `BankAccount.java`
- `SavingsAccount.java`
- `CreditAccount.java`
- `Transaction.java`
- `InsufficientBalanceException.java`
- `SmartBankApp.java` (Main class)

All classes are placed under package `com.meetpatel.smartbank`.

## Tech Stack
- Java 17
- JavaFX 21
- Gradle 8

## Run (Gradle)
```bash
./gradlew run
```

> If you see module errors, ensure JavaFX SDK is available and that the `--add-modules` JVM args are present (already configured in `build.gradle`).

## Structure
```
SmartBank-JavaFX/
├── build.gradle
├── settings.gradle
├── src/
│   └── main/
│       ├── java/com/meetpatel/smartbank/*.java
│       └── resources/
└── docs/
```

## License
MIT (add your name/year in LICENSE if you choose to apply one).
