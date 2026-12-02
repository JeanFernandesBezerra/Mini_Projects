# Tech Event Management System

An event participant management and access control system developed in Java via a Command-Line Interface (CLI). The project applies Object-Oriented Programming (OOP) principles, data structures from the Java Collections Framework, and custom exception handling.

## Project Objective

To consolidate core concepts of software architecture and backend development in Java, focusing on:
- Separation of concerns across the presentation layer (UI), business rules, in-memory persistence, and data validation.
- Strategic selection of data structures (`HashMap`, `HashSet`, and `ArrayList`) according to the complexity and requirements of each operation.
- Application of the four pillars of Object-Oriented Programming (Abstraction, Encapsulation, Inheritance, and Polymorphism).
- Safe control flow using both custom and built-in exceptions.

## Technologies and Features Used

- **Language:** Java 
- **Data Structures (`java.util`):**
  - `HashMap`: Primary storage for participants indexed by CPF for constant-time $O(1)$ lookups.
  - `HashSet`: Active session control (check-in/check-out), ensuring uniqueness and preventing duplicate entries.
  - `ArrayList`: Ordered, chronological audit trail (activity logs).
- **Native APIs:**
  - `java.time.LocalDateTime` and `DateTimeFormatter`: Accurate date and time stamping for log operations.
  - Regular Expressions (Regex): Format validation for CPF, name, and email.
  - `Scanner`: Console-based user input.

## System Architecture

The project is organized under the `tech_event` package and divided into the following classes:

- **`Participant` (Abstract Class):** Defines the base model for a participant, encapsulating core attributes (`name`, `cpf`, `email`, `active`) and establishing the abstract `ticketPrice()` contract.
- **`ParticipantCommon`:** Concrete subclass that inherits from `Participant` and implements the specific ticket pricing rule.
- **`PersonValidator`:** Utility class responsible for validating input formats (11-digit numeric CPF, alphabetic names, and email syntax) before persisting or querying data.
- **`DataBank`:** In-memory persistence layer backed by a `HashMap`. Manages participant registration, lookups, and status updates (*soft delete* via activation/deactivation).
- **`Session`:** Manages event attendance state using a `HashSet`. Enforces check-in and check-out rules, blocking inactive or already checked-in participants.
- **`Logs`:** Maintains a sequential history of actions (`CHECK-IN` and `CHECK-OUT`) in an `ArrayList`, supporting both full and CPF-filtered views.
- **`InvalidRegistrationDataException`:** Unchecked exception (*RuntimeException*) thrown whenever registration data violates validation rules.
- **`EventConsoleUI`:** User interface layer. Controls the menu loop, captures keyboard input, and centralizes exception handling to prevent abrupt crashes.
- **`Main`:** Application entry point. Handles dependency injection across modules (`DataBank`, `Logs`, `Session`, and `EventConsoleUI`) and ensures safe resource cleanup inside a `finally` block.

## Features

1. **Register Participant:** Registers new participants after validating CPF, name, and email, preventing duplicate entries.
2. **Check-in:** Records a participant's entry into the event, requiring them to be registered and have an active status.
3. **Check-out:** Records a participant's exit, freeing up their active session.
4. **Deactivate Participant:** Sets a participant's status to inactive without deleting their history from the system.
5. **Reactivate Participant:** Restores access for a previously deactivated participant.
6. **View Full History:** Displays all check-in and check-out records in chronological order with timestamps.
7. **View Specific History:** Filters and displays all activity logs associated with a specific CPF.
