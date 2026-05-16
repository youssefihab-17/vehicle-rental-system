# Vehicle Rental System

A robust console-based Vehicle Rental Management Application built in Java. This project models real-world business logic to manage inventories, register customers, process rentals, and dynamically calculate costs for different types of vehicles.

##  Core OOP Principles Demonstrated
* **Abstraction:** Implemented an abstract `Vehicle` class to handle common fields and a custom `Rentable` interface to enforce standard behaviors (`rentItem`, `returnItem`).
* **Inheritance:** Extended structural code by deriving specialized subclasses (`Car` and `Truck`) from the base `Vehicle` class.
* **Polymorphism:** Utilized both **Method Overriding** to calculate category-specific rental rates and **Method Overloading** to support multiple customer registration pathways.
* **Encapsulation:** Secured data integrity across all models by keeping variables `private` and exposing safe public getters and setters.

##  System Features & Business Logic
* **Dynamic Calculations:** * Automatically applies a 10% premium surcharge for cars newer than the 2023 model year.
  * Adds a flat daily fee of 100 EGP for SUV vehicle types.
  * Assesses a 200 EGP heavy-load insurance fee for trucks exceeding a 5-ton capacity.
* **Data Validation:** Enforces input checks ensuring names and contact numbers are provided during customer onboarding.
* **State Management:** Tracks inventory availability in real-time, preventing items from being double-rented.

