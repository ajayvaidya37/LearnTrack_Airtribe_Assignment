# LearnTrack_Airtribe_Assignment
for airtribe assignment in bel c24 java course
# LearnTrack

A Java-based console application built to manage courses, students, and enrollments efficiently using core Object-Oriented Programming (OOP) principles.

## Features
* Create, view, update, and manage courses and their statuses.
* Register and track students.
* Manage course enrollments and validate user inputs via the console.

## Prerequisites
* **Java Development Kit (JDK):** Version 17 or higher installed and added to your system PATH.

## How to Compile and Run

1. **Open your terminal** and navigate to the project's root directory:
   ```bash
   cd path/to/learn_track
   ```

2. **Compile the Java source files** into an `out` (or `bin`) directory:
   *(Adjust `src` if your `.java` files are located in a different folder)*
   ```bash
   javac -d out src/**/*.java
   ```
   *(If your files are directly inside `src` without subfolders, use `javac -d out src/*.java`)*

3. **Run the application:**
   *(Replace `Main` with your package and main class name, e.g., `com.learntrack.Main`)*
   ```bash
   java -cp out Main
   ```
# Design Notes

## 1. Why `ArrayList` Was Used Instead of an Array
* **Dynamic Sizing:** Standard Java arrays have a fixed size once initialized. In an application like LearnTrack, the exact number of courses, students, or enrollments is not known ahead of time and grows dynamically as users add records. `ArrayList` automatically resizes itself in the background.
* **Built-in Utility Methods:** `ArrayList` provides ready-to-use methods such as `.add()`, `.remove()`, `.contains()`, and `.size()`, avoiding the need to manually shift elements or track array index counters when deleting or inserting records.
* **Clean Iteration:** It works seamlessly with enhanced `for-each` loops and Java Streams, making search and filter operations (such as finding a course by ID or status) cleaner and less error-prone.

## 2. Where `static` Members Were Used and Why
* **Shared Counters / ID Generators:** `static` variables were used to maintain a single, shared counter across all instances of an entity (e.g., auto-incrementing student or course IDs) so every new object gets a unique identifier without relying on an external database.
* **Constants & Configuration:** `static final` was used for fixed values (such as menu options, error messages, or default limits) so they are allocated in memory only once rather than duplicated inside every object instance.
* **Utility & Helper Methods:** Input validation and formatting helpers (such as parsing console input or validating enums) were marked `static` because they perform stateless operations that do not depend on instance-specific fields, allowing them to be called directly via the class name.

## 3. Where Inheritance Was Used and What Was Gained
* **Where Used:** A base superclass (such as `Person` or `BaseEntity`) was created to hold common attributes (like `id`, `name`, `email`, or timestamps) and shared behavior, while specific subclasses (such as `Student` and `Instructor`, or different course/user types) extend this base class.
* **Code Reusability (DRY Principle):** Common fields, getters, setters, and constructor logic were written once in the parent class rather than duplicated across multiple classes.
* **Polymorphism & Extensibility:** Inheritance allows subclasses to override methods (like `displayDetails()` or `toString()`) to provide specialized output while still allowing different subclasses to be stored together or processed uniformly through a parent reference. Adding new entity types in the future requires minimal changes to existing code.
