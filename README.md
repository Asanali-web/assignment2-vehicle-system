# Assignment 2: Vehicle Management System

## A. Project Overview

This project is a simple Vehicle Management System written in Java for Assignment 2. It models different types of vehicles (`Car`, `Motorcycle`, `Truck`) and their drivers (`Driver`).

In this project I used:
- **Abstraction:** `Vehicle` is an abstract class. It has abstract methods `startEngine()` and `stopEngine()` because each vehicle starts and stops in its own way.
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` all extend `Vehicle`, so they share `brand`, `year`, `driver`, and basic methods without rewriting the same code.
- **Composition and Aggregation:** Every `Vehicle` has a `Driver` field (`has-a` relationship). In `Main.java`, `driver1` is assigned to both the `Car` and the `Truck`, showing that one driver can be linked to multiple vehicles.

## B. Class Hierarchy

- **`Vehicle` (abstract superclass)**
  - Fields: `protected String brand`, `protected int year`, `Driver driver` (default/package-private)
  - Constructor: `Vehicle(String brand, int year)` sets `brand`, `year`, and starts `driver` as `null`
  - Abstract methods: `startEngine()`, `stopEngine()`
  - Concrete methods: `displayInfo()`, `setDriver(Driver driver)`, `getDriver()`, `displayDriverInfo()`

- **`Car` (extends `Vehicle`)**
  - Extra fields: `private int doors`, `private String fuelType`
  - Calls `super(brand, year)` in the constructor
  - Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`

- **`Motorcycle` (extends `Vehicle`)**
  - Extra field: `private boolean hasSidecar`
  - Calls `super(brand, year)` in the constructor
  - Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`

- **`Truck` (extends `Vehicle`)**
  - Extra fields: `private double capacity`, `private int numAxles`
  - Calls `super(brand, year)` in the constructor
  - Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`

- **`Driver`**
  - Fields: `private String name`, `private String licenseNumber`
  - Methods: `getName()`, `getLicenseNumber()`, `displayDriverInfo()`

### Overridden Methods
Each subclass overrides `startEngine()` and `stopEngine()` to print a message for that specific vehicle type. Each subclass also overrides `displayInfo()`, calls `super.displayInfo()` to print the brand and year, and then prints its own extra fields.

### Access Modifiers Used
- `private` is used for fields that belong only to one class (`doors`, `fuelType`, `hasSidecar`, `capacity`, `numAxles`, `name`, `licenseNumber`) to keep them encapsulated.
- `protected` is used for `brand` and `year` in `Vehicle` so subclasses can use them directly (for example, inside `startEngine()`).
- Default (no modifier) is used for `Driver driver` in `Vehicle` so classes in the same package can access it if needed.

### UML Diagram
<img width="1580" height="778" alt="Снимок экрана 2026-12-23 163213" src="https://github.com/user-attachments/assets/d5bcd96d-1b0d-4dc3-a16e-7863f8650155" />


## C. Instructions to Compile and Run

Open a terminal inside the project folder and run:

```bash
cd src
javac *.java
java Main
```

Or from the root folder of the project:

```bash
javac src/*.java
java -cp src Main
```

## D. Screenshots

Program output:

<img width="1196" height="652" alt="Снимок экрана 2026-12-23 154652" src="https://github.com/user-attachments/assets/fdf78e92-d485-4faf-b53e-4c13878777d1" />


## E. Reflection

Using inheritance made the code much shorter and easier to manage. Instead of writing `brand`, `year`, and driver handling in three separate classes, I put them once in `Vehicle` and reused them with `extends` and `super(brand, year)`. Method overriding also helped because I could put all vehicles into one `Vehicle[]` array and call `startEngine()`, `displayInfo()`, and `stopEngine()` in a single loop, while still getting different output for the car, motorcycle, and truck.

At first, it was a bit confusing to decide when to use `protected` vs default (no modifier) vs `private`. If a field is `private`, subclasses cannot read it directly without a getter, so making `brand` and `year` `protected` made `startEngine()` cleaner. For `driver`, using default access works here because all files are in the same folder/package, but I had to remember that it would not be accessible if subclasses were moved to another package later. I also made sure to check for `null` before calling methods on `driver` or `vehicle` so the program does not crash if a driver is not assigned.
