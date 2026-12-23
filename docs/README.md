![img.png](img.png)# Vehicle Management System

## Project Overview

This is a small Java program that works with different types of vehicles: cars, motorcycles and trucks. Each vehicle has a brand and a year, can start and stop its engine, and can have a driver.

The project uses:

- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle`, so they get the common fields and methods from it.
- **Abstraction:** `Vehicle` is an abstract class. It says that every vehicle must be able to start and stop, but each subclass decides how.
- **Composition and aggregation:** every `Vehicle` has a `Driver` field. One driver can be assigned to several vehicles. The driver object is created outside the vehicle, so it can exist without it.

## Class Hierarchy

```
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck
```

| Class | Own fields | What it does |
|---|---|---|
| `Vehicle` | `brand`, `year`, `driver` | Base class for all vehicles |
| `Car` | `doors`, `fuelType` | A car |
| `Motorcycle` | `hasSidecar` | A motorcycle |
| `Truck` | `capacity`, `numAxles` | A truck |
| `Driver` | `name`, `licenseNumber` | Stores driver information |

### Overridden methods

All three subclasses override `startEngine()` and `stopEngine()`. Each one prints its own message.

`displayInfo()` is not overridden. It is written once in `Vehicle` and prints the brand and year. `showDriver()` is also in `Vehicle` and prints the driver information, or "No driver assigned" if there is no driver.

### Access modifiers

- `private`: fields that only their own class needs, for example `doors`, `capacity`, `name` and `driver`.
- `protected`: `brand` and `year` in `Vehicle`, so subclasses can use them.
- `public`: constructors and methods that are called from other classes.

## How to Compile and Run

```
cd src
javac *.java
java Main
```

## Screenshots

![Program output](docs/screenshots/output.png)

## Reflection

Inheritance made the project easier because I did not have to write `brand`, `year` and `displayInfo()` three times. I wrote them once in `Vehicle` and the other classes just use them through `super`. Method overriding let each vehicle start and stop in its own way, while in `Main` I could still put all of them into one array and call the same methods in a loop.

The hardest part for me was that method names have to match exactly. I had typos in `startEngine` and a wrong capital letter in `showDriver`, and Java showed errors until I fixed them. About access modifiers, `protected` lets subclasses use `brand` directly. Default access (no modifier) only works inside the same package, and since all my files are in one folder, I would not see much difference between them here.
