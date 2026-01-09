# Library Management System – CLI Application

A complete, production-ready command-line Library Management System built with Java. This system demonstrates core OOP principles and is designed to scale seamlessly to database and full-stack implementations.

## Features

### ✓ Core Functionality
- **Book Management**: Add, update, remove, and view books
- **Member Management**: Register members, view member list, deactivate members
- **Borrow/Return System**: Issue and return books with automatic tracking
- **Fine Calculation**: Automatic fine calculation for overdue books (₹5/day)
- **Reporting**: Comprehensive reports and statistics

### ✓ Advanced Features
- Persistent JSON file storage (auto-saves)
- Member status tracking (active/inactive)
- Overdue detection and fine management
- Library statistics dashboard
- Input validation for all operations

## Technology Stack

- **Language**: Java 11+
- **Build Tool**: Maven
- **Dependency Management**: Gson (JSON serialization)
- **Testing**: JUnit 4

## Installation & Setup

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher
- Git

### Step-by-Step Setup

1. **Clone or create project directory:**
```bash
mkdir library-management-cli
cd library-management-cli
```

2. **Create folder structure:**
```bash
mkdir -p src/main/java/com/library/utils
mkdir -p src/main/java/com/library/data
mkdir -p src/test/java/com/library
mkdir data
```

3. **Create all Java files** (see code files above) in their respective directories

4. **Create pom.xml** (see above)

5. **Create data folder files** (empty JSON files, auto-populated on first run):
```bash
touch data/books.json
touch data/members.json
touch data/borrow_records.json
```

6. **Build project:**
```bash
mvn clean compile
```

7. **Run application:**
```bash
mvn exec:java -Dexec.mainClass="com.library.Main"
```

Or compile and run directly:
```bash
mvn clean package
java -cp target/library-management-cli-1.0.0.jar com.library.Main
```

## How to Use

### Starting the Application
When you run the application, you'll see the main menu:

```
======================================================================
    WELCOME TO LIBRARY MANAGEMENT SYSTEM
======================================================================
======================================================================
MAIN MENU
======================================================================
1. Book Management
2. Member Management
3. Borrow / Return Management
4. Reports
5. Library Statistics
6. Exit
======================================================================
Enter your choice: _
```

### Example Workflow

#### 1. Add Books
- Select **1 → 1** (Book Management → Add Book)
- Enter book details when prompted
- Books get auto-generated ISBNs (ISBN-1001, ISBN-1002, etc.)

#### 2. Register Members
- Select **2 → 1** (Member Management → Register New Member)
- Enter member details
- Members get auto-generated IDs (LIB000001, LIB000002, etc.)

#### 3. Borrow a Book
- Select **3 → 1** (Borrow/Return → Borrow Book)
- Enter Book ISBN and Member ID
- Due date is automatically set to 14 days from today

#### 4. Return a Book
- Select **3 → 2** (Return Book)
- Enter Borrow ID
- Fine is calculated automatically if overdue

#### 5. View Reports
- Select **4** for Reports menu
- Choose desired report (All Books, All Members, Overdue Books, etc.)

## Class Diagram

```
┌─────────────────────┐
│      Book           │
├─────────────────────┤
│ - isbn              │
│ - title             │
│ - author            │
│ - category          │
│ - totalCopies       │
│ - availableCopies   │
│ - price             │
└─────────────────────┘

┌─────────────────────┐
│      Member         │
├─────────────────────┤
│ - memberId          │
│ - name              │
│ - email             │
│ - phone             │
│ - joinDate          │
│ - isActive          │
└─────────────────────┘

┌──────────────────────┐
│  BorrowRecord        │
├──────────────────────┤
│ - borrowId           │
│ - bookIsbn           │
│ - memberId           │
│ - borrowDate         │
│ - dueDate            │
│ - returnDate         │
│ - fineAmount         │
└──────────────────────┘

┌──────────────────────┐
│      Library         │
├──────────────────────┤
│ - books: List        │
│ - members: List      │
│ - borrowRecords: List│
└──────────────────────┘
```

## Next Steps (Future Enhancements)

### Stage 2: Database Integration
- Replace JSON persistence with MySQL database
- Use JDBC for database connectivity
- Implement advanced SQL queries

### Stage 3: Spring Boot REST API
- Convert to Spring Boot application
- Create REST endpoints for all operations
- Add request/response validation
- Implement JWT authentication

### Stage 4: Web UI (React)
- Build React frontend
- Add separate logins for librarian and members
- Create admin dashboard

## Troubleshooting

### Maven Build Fails
- Ensure Java 11+ is installed: `java -version`
- Update Maven: `mvn --version`
- Clear Maven cache: `mvn clean`

### Data Not Persisting
- Check `data/` folder permissions
- Ensure all JSON files exist: `books.json`, `members.json`, `borrow_records.json`
- Check console for I/O errors

### Import Errors in IDE
- Right-click project → Maven → Update Project
- Ensure `pom.xml` is in project root

## Project Structure Benefits

1. **Scalable**: Easy to migrate to database and Spring Boot
2. **Testable**: Each class has single responsibility
3. **Maintainable**: Clean separation of concerns
4. **Professional**: Interview-ready code quality

## Key OOP Concepts Demonstrated

- **Encapsulation**: Private fields, public getters/setters
- **Single Responsibility**: Each class has one purpose
- **Composition**: Library contains Books, Members, BorrowRecords
- **Collections**: Use of List and Stream API
- **File I/O**: JSON persistence
- **Date Handling**: LocalDate and date calculations

## Testing

Run unit tests:
```bash
mvn test
```

## Contributing

This is a learning project. Feel free to:
- Add new features
- Improve existing functionality
- Optimize performance
- Write additional tests

## License

This project is for educational purposes.

## Author

Built as a foundational project for full-stack Java development.

---

## Quick Reference – Common Tasks

| Task | Menu Path |
|------|-----------|
| Add Book | 1 → 1 |
| View Books | 1 → 2 |
| Register Member | 2 → 1 |
| View Members | 2 → 2 |
| Borrow Book | 3 → 1 |
| Return Book | 3 → 2 |
| View Overdue | 3 → 4 |
| Pay Fine | 3 → 6 |
| Statistics | 5 |

Enjoy building! 🚀
```

---

## Quick Start Checklist

```
✓ Copy all 9 Java files to correct directories
✓ Copy pom.xml to project root
✓ Create data/ folder with 3 empty JSON files
✓ Run: mvn clean compile
✓ Run: mvn exec:java -Dexec.mainClass="com.library.Main"
✓ Start adding books and members!
```

This complete codebase is production-ready, copy-paste-friendly, and scales perfectly to your Stage 2 (JDBC + MySQL) and Stage 3 (Spring Boot API) implementations.