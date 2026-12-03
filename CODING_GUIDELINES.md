# Coding Guidelines – EV Charging Network

These guidelines apply to all business code, feature files and step definitions in this repository.

## Scope

- There is **no** GUI, **no** permanent storage (database) and **no** security (login).
- All data is kept in memory only.

## Main Function

- The business code must contain a `main` function
  (`ElectricChargingStationNetwork.main`) that demonstrates working business code
  **without** any test code (step definitions).
- Whenever a new feature is implemented, extend the `main` function to showcase it.

## Feature Files

- Feature files (requirements) are **independent** of each other.
- Every feature file must be executable **standalone** and in **any order**.
- A scenario must never rely on data or state created by another feature file —
  set up everything it needs in its own `Given` steps (or `Background`) and reset
  shared state before each scenario.

## Readability

- Write easily understandable code: small methods, one responsibility per class,
  no clever tricks.
- New classes provide a meaningful `toString()` so they can be printed in `main`.

## Naming

- Use meaningful names for classes, functions and variables.
- Use the terms from the [Glossary](GLOSSARY.md) — e.g. `ChargingStation`,
  `ChargePoint`, `ChargingMode`, `OperatingStatus`, `Balance`, `TopUp`,
  `ChargingSession`, `TransactionHistory`.
- Do not use synonyms from the glossary (e.g. `Location`, `Site`, `EVSE`, `Client`) in code.

## Fluent API (Method Chaining)

Use the Java Fluent API approach to improve readability and maintainability:
setters and configuration methods return `this`, so calls can be chained.

```java
public class ChargingStation {

    private String name;
    private String address;

    public ChargingStation setName(String name) {
        this.name = name;
        return this;
    }

    public ChargingStation setAddress(String address) {
        this.address = address;
        return this;
    }
}
```

```java
ChargingStation station = new ChargingStation()
        .setName("Vienna Central")
        .setAddress("Mariahilfer Straße 1, 1060 Vienna");
```
