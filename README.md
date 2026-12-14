# Custom In-Memory Database Management System

## Project Overview

This project implements a custom in-memory database management system using Java. It allows users to store, retrieve, update, and remove data using key-value pairs.

The database supports multiple data types, including Strings, Integers, Arrays, and Custom Objects. It also provides transaction management, data persistence, command execution, and an observer mechanism to track database changes.

The project follows object-oriented programming principles and uses several design patterns to maintain modularity and extensibility.

## Key Features

- **Key-Value Storage:** Store and manage data using unique keys.
- **Multiple Data Types:** Supports Strings, Integers, Doubles, Arrays, and Custom Objects.
- **Nested Data Structures:** Supports nested arrays and custom objects.
- **CRUD Operations:** Perform Put, Get, and Remove operations.
- **Transaction Management:** Supports Commit and Abort operations.
- **Data Persistence:** Saves database snapshots to files.
- **Command Pattern:** Maintains and executes database operations.
- **Observer Pattern:** Notifies registered observers when database values change.
- **Cursor Management:** Provides cursors to access and monitor database values.
- **Exception Handling:** Handles missing keys and incompatible data types.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Jackson JSON Library
- JUnit 5
- Java Collections Framework
- File Handling and Serialization

## Design Patterns Used

### 1. Command Pattern
Encapsulates database operations such as Put and Remove into separate command classes.

### 2. Memento Pattern
Maintains database snapshots to restore previously saved database states.

### 3. Observer Pattern
Notifies registered observers whenever database values are modified.

### 4. Decorator Pattern
Uses executor classes to extend database, array, and object operations with additional functionality.


## Database Operations

### 1. Put Operation
Stores a value against a specific key.

### 2. Get Operation
Retrieves a value using its associated key.

### 3. Remove Operation
Removes an existing key-value pair from the database.

### 4. Transaction Operations

- **Commit:** Permanently applies transaction operations.
- **Abort:** Reverts transaction operations.

### 5. Cursor Operations

Creates a cursor for a database key and allows observers to receive notifications when the associated data changes.

## Data Persistence

The project uses file handling and Java serialization to maintain database state.

- `dbSnapshot.txt`: Stores database snapshots.
- `commands.txt`: Maintains a history of database operations.

The database can recover its state using saved snapshots and previously recorded commands.

## Exception Handling

The project implements custom exceptions:

- `KeyNotFoundException`: Thrown when a requested key does not exist.
- `IncompatibleTypeException`: Thrown when accessing a value using an incompatible data type.

## Unit Testing

JUnit 5 is used to test the database functionality.

Test coverage includes:

- Database Put and Get operations.
- Database Remove operations.
- Array and Custom Object handling.
- Exception handling.
- Cursor and Observer functionality.
- Memento and Command Pattern functionality.
- Transaction Commit and Abort operations.


