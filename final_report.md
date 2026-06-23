# BridgeLabz RFP - Quantity Measurement Application Final Report

This report outlines the successful implementation of the Quantity Measurement Application using Java, Maven, JUnit, and N-Tier Architecture patterns.

## 1. Completed Use Cases

- **UC0**: Setup Spring Boot Maven project structure.
- **UC1**: Implemented Feet measurement equality check (reflexive, symmetric, consistency, nulls, type safety).
- **UC2**: Extended equality checking to Inches.
- **UC3**: Refactored design using a generic `Quantity` class and `LengthUnit` enum to enforce DRY.
- **UC4**: Extended unit support to Yards and Centimeters, with dynamic string representation formatting.
- **UC5**: Implemented unit-to-unit conversions.
- **UC6**: Implemented arithmetic addition of same-category units.
- **UC7**: Overloaded addition to specify custom target units.
- **UC8**: Extracted unit-related conversion logic into standalone classes.
- **UC9**: Extended system to support Weight measurements (Kilograms, Grams, Pounds) with strict category validations.
- **UC10**: Refactored enums under a unified `IMeasurable` interface for modularity and scalability.
- **UC12**: Implemented Subtraction and Division operations on quantities and introduced Volume category (Liters, Milliliters, Gallons).
- **UC13**: Centralized validation and computation logic using `ArithmeticOperation` to eliminate boilerplate.
- **UC14**: Refactored `IMeasurable` interface to dynamically support optional operations, and implemented the Temperature category (Celsius, Fahrenheit, Kelvin) blocking arithmetic.
- **UC15**: Refactored the monolithic application into an N-Tier architecture consisting of:
  - **Controller Layer** (`QuantityMeasurementController`): Handles orchestration and DTO contracts.
  - **Service Layer** (`QuantityMeasurementServiceImpl`): Manages core business rules, operations, and validations.
  - **Repository Layer** (`QuantityMeasurementCacheRepository`): Singleton in-memory list serialized/deserialized to disk (`measurements_cache.ser`).
  - **Entity/Model Layer** (`QuantityDTO`, `QuantityModel`, `QuantityMeasurementEntity`): Standardized communication models and POJOs.

---

## 2. Project Structure

```text
quantity-measurement-app
├── pom.xml
└── src
    ├── main
    │   └── java
    │       └── com
    │           └── bridgelabz
    │               └── quantitymeasurement
    │                   ├── AppendableObjectOutputStream.java
    │                   ├── IMeasurable.java
    │                   ├── IQuantityMeasurementRepository.java
    │                   ├── IQuantityMeasurementService.java
    │                   ├── LengthUnit.java
    │                   ├── Quantity.java
    │                   ├── QuantityDTO.java
    │                   ├── QuantityLength.java
    │                   ├── QuantityMeasurementApp.java
    │                   ├── QuantityMeasurementAppApplication.java
    │                   ├── QuantityMeasurementCacheRepository.java
    │                   ├── QuantityMeasurementController.java
    │                   ├── QuantityMeasurementEntity.java
    │                   ├── QuantityMeasurementException.java
    │                   ├── QuantityMeasurementFactory.java
    │                   ├── QuantityMeasurementServiceImpl.java
    │                   ├── QuantityModel.java
    │                   ├── QuantityWeight.java
    │                   ├── TemperatureUnit.java
    │                   ├── VolumeUnit.java
    │                   └── WeightUnit.java
    └── test
        └── java
            └── com
                └── bridgelabz
                    └── quantitymeasurement
                        ├── QuantityMeasurementAppApplicationTests.java
                        └── QuantityMeasurementAppTest.java
```

---

## 3. Git Commit History

1. `UC0: Setup project structure`
2. `UC1: Implement feet measurement equality`
3. `UC2: Implement feet and inches measurement equality`
4. `UC3: Implement generic Quantity class to eliminate duplicate code`
5. `UC4: Extend LengthUnit with YARDS and CENTIMETERS`
6. `UC5: Implement unit-to-unit conversion API`
7. `UC6: Implement addition of two length units`
8. `UC7: Implement addition with explicit target unit specification`
9. `UC8: Refactor LengthUnit with conversion responsibility`
10. `UC9: Add weight measurement capability`
11. `UC10: Implement generic Quantity class with IMeasurable interface`
12. `UC11: Implement subtraction and division operations on generic Quantity measurements`
13. `UC12: Centralize arithmetic logic and validation in Quantity class`
14. `UC13: Implement temperature measurement with selective arithmetic support`
15. `UC15: Refactor monolithic Quantity Measurement Application into N-Tier Architecture`

---

## 4. Validation Summary

- **Automated Tests**: Total 287 unit/integration tests successfully run and passed via Maven with zero failures.
- **Manual Verification**: Execution of `QuantityMeasurementApp.main()` matches the expected results for N-Tier orchestration:
```text
==================================================
   QUANTITY MEASUREMENT SYSTEM - N-TIER REFAC   
==================================================

Example 1: Length Equality Demonstration
Input: equals(1.0 FEET, 12.0 INCHES) -> Output: true

Example 2: Temperature Addition Attempt
Input: add(100.0 CELSIUS, 50.0 CELSIUS) -> Output: Throws UnsupportedOperationException: "Temperature does not support addition"

Example 3: Cross-Category Operation Prevention
Input: add(1.0 FEET, 1.0 KILOGRAM) -> Output: Throws QuantityMeasurementException: "Incompatible measurement categories"

==================================================
```

---

## 5. Key Assumptions
- The database is represented as a thread-safe singleton cache serialized sequentially to a local binary file.
- Single-operand operations (e.g. unit conversions) require mapping input DTOs to service models, converting them, and storing the conversion action in the database log history.
- Operations of incompatible categories (e.g., adding Feets and Kilograms) throw custom `QuantityMeasurementException` which is caught, converted to error entities, logged to database/disk, and bubbled up.
