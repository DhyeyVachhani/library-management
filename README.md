# Library Management System

A robust, CLI-based Library Management System built with Spring Boot. This application allows librarians to manage books, register members, and track borrowing activities with ease.

## Features

- **Book Management**: Add new books with title, author, and quantity.
- **Member Registration**: Register new library members.
- **Borrowing System**: Facilitate book borrowing with automated availability checks and member borrowing limits.
- **Return System**: Process book returns and update library stock.
- **Library Status**: View a comprehensive summary of total, borrowed, and available books.
- **Member Activity**: Display all books currently borrowed by a specific member.

## Technical Stack

- **Java**: Version 25
- **Framework**: Spring Boot 4.0.2
- **Database**: H2 (In-memory)
- **Build Tool**: Maven

## Prerequisites

- **Java 25** or higher installed.
- **Maven** installed (or use the provided `./mvnw` wrapper).

## Running the Application

The application processes commands from a text file. Each line in the file should represent a single command.

### Command Syntax

| Command | Arguments | Description |
| :--- | :--- | :--- |
| `add_book` | `<title> <author> <copies>` | Adds a new book to the library. |
| `register_member` | `<name>` | Registers a new member. |
| `borrow_book` | `<member_id> <book_id>` | Records a book being borrowed. |
| `return_book` | `<member_id> <book_id>` | Records a book being returned. |
| `check_availability` | `<book_id>` | Shows available copies of a book. |
| `display_member_books` | `<member_id>` | Lists books borrowed by a member. |
| `display_library_status` | No arguments | Shows overall library status. |

### Execution via CLI

To run the application with a sample input file (e.g., `sample_input.txt`):

```bash
mvn spring-boot:run -Dspring-boot.run.arguments="sample_input.txt" -Dspring.main.banner-mode=off
```

> [!TIP]
> Setting `-Dspring.main.banner-mode=off` helps in getting a cleaner output focus mainly on the library logic logs.

## Testing

The project includes both unit and integration tests. To run all tests:

```bash
mvn test
```

### Verification Script

You can also use the professional verification script provided:

```bash
chmod +x verify_output.sh
./verify_output.sh
```

## API Endpoints

The system also exposes REST APIs for all library operations.

### Books API
- `POST /books`: Add a new book.
  - Body: `{"title": "String", "author": "String", "totalCopies": int}`
- `GET /books/{id}`: Check availability of a book by ID.
- `GET /books/status`: Display overall library status.

### Member API
- `POST /members`: Register a new member.
  - Body: `{"name": "String"}`
- `GET /members/{id}/books`: Display books borrowed by a member.
- `POST /members/{memberId}/borrow/{bookId}`: Borrow a book.
- `POST /members/{memberId}/return/{bookId}`: Return a book.

## Project Structure


- `src/main/java/.../command`: Contains logic for parsing and executing CLI commands.
- `src/main/java/.../model`: Entity classes (Book, Member).
- `src/main/java/.../service`: Core business logic for library operations.
- `src/main/java/.../repository`: Data access layer using Spring Data JPA.
- `src/main/java/.../exception`: Custom exception handling for library-specific errors.