// submission update
# Library Management System

## Overview

This project is a simple Library Management System implemented in Java using Object-Oriented Design principles.

It supports managing books, patrons, and lending operations efficiently.

---

## Features

### Book Management

* Add, remove, update books
* Search books by title, author, or ISBN

### Patron Management

* Add patrons
* Track borrowing history

### Lending System

* Checkout books
* Return books
* Track loans

### Reservation System

* Users can reserve books
* Notification when book becomes available (Observer Pattern)

### Recommendation System

* Suggest books based on user's borrowing history (Strategy Pattern)

---

## Design Patterns Used

### Observer Pattern

Used for reservation notifications.
When a book becomes available, the next user in queue is notified.

### Strategy Pattern

Used for recommendation system.
Allows changing recommendation logic easily.

---

## Design Principles

* Followed SOLID principles
* Separation of concerns using service classes
* Clean and modular code structure

---

## Project Structure

* model → core entities (Book, Patron, Loan)
* service → business logic
* observer → notification system
* strategy → recommendation system
* main → entry point

---

## How to Run

Compile:
javac main/LibraryApp.java

Run:
java main.LibraryApp

---

## Future Improvements

* Add database support
* REST API layer
* UI interface
* Multi-branch support

Class Diagram:

+------------------+
|      Book        |
+------------------+
| id               |
| title            |
| author           |
| isIssued         |
+------------------+

        ↑
        |
+------------------+
|    Library       |
+------------------+
| addBook()        |
| issueBook()      |
| returnBook()     |
+------------------+

        ↑
        |
+------------------+
|     User         |
+------------------+
| id               |
| name             |
+------------------+
## Key Design Decisions

- Used Loan class to track borrowing lifecycle
- Used Queue in Book for reservation handling
- Observer pattern ensures users are notified when book becomes available
- Strategy pattern allows flexible recommendation logic
