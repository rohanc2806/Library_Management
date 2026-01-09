package com.library;

import com.library.utils.DateUtils;
import com.library.utils.IdGenerator;
import com.library.utils.ValidationUtils;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static Library library;
    private static Scanner scanner;

    public static void main(String[] args) {
        library = new Library();
        scanner = new Scanner(System.in);

        System.out.println("\n" + "=".repeat(70));
        System.out.println("   WELCOME TO LIBRARY MANAGEMENT SYSTEM");
        System.out.println("=".repeat(70));

        boolean running = true;
        while (running) {
            displayMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    bookManagement();
                    break;
                case "2":
                    memberManagement();
                    break;
                case "3":
                    borrowReturnManagement();
                    break;
                case "4":
                    reports();
                    break;
                case "5":
                    library.displayStatistics();
                    break;
                case "6":
                    running = false;
                    System.out.println("\n✓ Thank you for using Library Management System!");
                    break;
                default:
                    System.out.println("\n✗ Invalid choice! Please try again.");
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("MAIN MENU");
        System.out.println("=".repeat(70));
        System.out.println("1. Book Management");
        System.out.println("2. Member Management");
        System.out.println("3. Borrow / Return Management");
        System.out.println("4. Reports");
        System.out.println("5. Library Statistics");
        System.out.println("6. Exit");
        System.out.println("=".repeat(70));
        System.out.print("Enter your choice: ");
    }

    // ========== BOOK MANAGEMENT ==========
    private static void bookManagement() {
        boolean inBookMenu = true;
        while (inBookMenu) {
            System.out.println("\n" + "=".repeat(70));
            System.out.println("BOOK MANAGEMENT");
            System.out.println("=".repeat(70));
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Update Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Back to Main Menu");
            System.out.println("=".repeat(70));
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    addBook();
                    break;
                case "2":
                    library.viewAllBooks();
                    break;
                case "3":
                    updateBook();
                    break;
                case "4":
                    removeBook();
                    break;
                case "5":
                    inBookMenu = false;
                    break;
                default:
                    System.out.println("\n✗ Invalid choice!");
            }
        }
    }

    private static void addBook() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("ADD NEW BOOK");
        System.out.println("-".repeat(70));

        String isbn = IdGenerator.generateBookIsbn();
        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine().trim();
        if (!ValidationUtils.isValidName(title)) {
            System.out.println("\n✗ Invalid title!");
            return;
        }

        System.out.print("Enter Author Name: ");
        String author = scanner.nextLine().trim();
        if (!ValidationUtils.isValidName(author)) {
            System.out.println("\n✗ Invalid author name!");
            return;
        }

        System.out.print("Enter Category: ");
        String category = scanner.nextLine().trim();
        if (!ValidationUtils.isValidName(category)) {
            System.out.println("\n✗ Invalid category!");
            return;
        }

        System.out.print("Enter Total Copies: ");
        String copiessInput = scanner.nextLine().trim();
        if (!ValidationUtils.isValidPositiveNumber(copiessInput)) {
            System.out.println("\n✗ Invalid number!");
            return;
        }
        int copies = Integer.parseInt(copiessInput);

        System.out.print("Enter Price (₹): ");
        String priceInput = scanner.nextLine().trim();
        if (!ValidationUtils.isValidDouble(priceInput)) {
            System.out.println("\n✗ Invalid price!");
            return;
        }
        double price = Double.parseDouble(priceInput);

        Book book = new Book(isbn, title, author, category, copies, price);
        library.addBook(book);
    }

    private static void updateBook() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("UPDATE BOOK");
        System.out.println("-".repeat(70));

        System.out.print("Enter ISBN of Book to Update: ");
        String isbn = scanner.nextLine().trim();

        Book existingBook = library.findBook(isbn);
        if (existingBook == null) {
            System.out.println("\n✗ Book not found!");
            return;
        }

        System.out.print("Enter New Title (or press Enter to keep existing): ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) title = existingBook.getTitle();

        System.out.print("Enter New Author (or press Enter to keep existing): ");
        String author = scanner.nextLine().trim();
        if (author.isEmpty()) author = existingBook.getAuthor();

        System.out.print("Enter New Category (or press Enter to keep existing): ");
        String category = scanner.nextLine().trim();
        if (category.isEmpty()) category = existingBook.getCategory();

        System.out.print("Enter New Price (or press Enter to keep existing): ");
        String priceInput = scanner.nextLine().trim();
        double price = existingBook.getPrice();
        if (!priceInput.isEmpty()) {
            if (!ValidationUtils.isValidDouble(priceInput)) {
                System.out.println("\n✗ Invalid price!");
                return;
            }
            price = Double.parseDouble(priceInput);
        }

        Book updatedBook = new Book(isbn, title, author, category, existingBook.getTotalCopies(), price);
        java.lang.reflect.Field availableField;
        try {
            availableField = Book.class.getDeclaredField("availableCopies");
            availableField.setAccessible(true);
            availableField.setInt(updatedBook, existingBook.getAvailableCopies());
        } catch (NoSuchFieldException | IllegalAccessException e) {
            System.err.println("Error updating book: " + e.getMessage());
        }

        library.updateBook(isbn, updatedBook);
    }

    private static void removeBook() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("REMOVE BOOK");
        System.out.println("-".repeat(70));

        System.out.print("Enter ISBN of Book to Remove: ");
        String isbn = scanner.nextLine().trim();
        library.removeBook(isbn);
    }

    // ========== MEMBER MANAGEMENT ==========
    private static void memberManagement() {
        boolean inMemberMenu = true;
        while (inMemberMenu) {
            System.out.println("\n" + "=".repeat(70));
            System.out.println("MEMBER MANAGEMENT");
            System.out.println("=".repeat(70));
            System.out.println("1. Register New Member");
            System.out.println("2. View All Members");
            System.out.println("3. Deactivate Member");
            System.out.println("4. Back to Main Menu");
            System.out.println("=".repeat(70));
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    registerMember();
                    break;
                case "2":
                    library.viewAllMembers();
                    break;
                case "3":
                    deactivateMember();
                    break;
                case "4":
                    inMemberMenu = false;
                    break;
                default:
                    System.out.println("\n✗ Invalid choice!");
            }
        }
    }

    private static void registerMember() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("REGISTER NEW MEMBER");
        System.out.println("-".repeat(70));

        String memberId = IdGenerator.generateMemberId();

        System.out.print("Enter Member Name: ");
        String name = scanner.nextLine().trim();
        if (!ValidationUtils.isValidName(name)) {
            System.out.println("\n✗ Invalid name!");
            return;
        }

        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();
        if (!ValidationUtils.isValidEmail(email)) {
            System.out.println("\n✗ Invalid email!");
            return;
        }

        System.out.print("Enter Phone (10 digits): ");
        String phone = scanner.nextLine().trim();
        if (!ValidationUtils.isValidPhone(phone)) {
            System.out.println("\n✗ Invalid phone!");
            return;
        }

        Member member = new Member(memberId, name, email, phone);
        library.registerMember(member);
    }

    private static void deactivateMember() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("DEACTIVATE MEMBER");
        System.out.println("-".repeat(70));

        System.out.print("Enter Member ID to Deactivate: ");
        String memberId = scanner.nextLine().trim();
        library.deactivateMember(memberId);
    }

    // ========== BORROW/RETURN MANAGEMENT ==========
    private static void borrowReturnManagement() {
        boolean inBorrowMenu = true;
        while (inBorrowMenu) {
            System.out.println("\n" + "=".repeat(70));
            System.out.println("BORROW / RETURN MANAGEMENT");
            System.out.println("=".repeat(70));
            System.out.println("1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. View Borrow History");
            System.out.println("4. View Overdue Books");
            System.out.println("5. View Members with Fines");
            System.out.println("6. Pay Fine");
            System.out.println("7. Back to Main Menu");
            System.out.println("=".repeat(70));
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    borrowBook();
                    break;
                case "2":
                    returnBook();
                    break;
                case "3":
                    library.viewBorrowHistory();
                    break;
                case "4":
                    library.viewOverdueBooks();
                    break;
                case "5":
                    library.viewMembersWithFines();
                    break;
                case "6":
                    payFine();
                    break;
                case "7":
                    inBorrowMenu = false;
                    break;
                default:
                    System.out.println("\n✗ Invalid choice!");
            }
        }
    }

    private static void borrowBook() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("BORROW BOOK");
        System.out.println("-".repeat(70));

        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine().trim();

        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();

        library.borrowBook(isbn, memberId);
    }

    private static void returnBook() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("RETURN BOOK");
        System.out.println("-".repeat(70));

        System.out.print("Enter Borrow ID: ");
        String borrowId = scanner.nextLine().trim();

        library.returnBook(borrowId);
    }

    private static void payFine() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("PAY FINE");
        System.out.println("-".repeat(70));

        System.out.print("Enter Borrow ID: ");
        String borrowId = scanner.nextLine().trim();

        System.out.print("Enter Amount to Pay (₹): ");
        String amountInput = scanner.nextLine().trim();

        if (!ValidationUtils.isValidDouble(amountInput)) {
            System.out.println("\n✗ Invalid amount!");
            return;
        }

        double amount = Double.parseDouble(amountInput);
        library.payFine(borrowId, amount);
    }

    // ========== REPORTS ==========
    private static void reports() {
        boolean inReportMenu = true;
        while (inReportMenu) {
            System.out.println("\n" + "=".repeat(70));
            System.out.println("REPORTS");
            System.out.println("=".repeat(70));
            System.out.println("1. View All Books");
            System.out.println("2. View All Members");
            System.out.println("3. View Borrow History");
            System.out.println("4. View Overdue Books");
            System.out.println("5. View Members with Fines");
            System.out.println("6. Library Statistics");
            System.out.println("7. Back to Main Menu");
            System.out.println("=".repeat(70));
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    library.viewAllBooks();
                    break;
                case "2":
                    library.viewAllMembers();
                    break;
                case "3":
                    library.viewBorrowHistory();
                    break;
                case "4":
                    library.viewOverdueBooks();
                    break;
                case "5":
                    library.viewMembersWithFines();
                    break;
                case "6":
                    library.displayStatistics();
                    break;
                case "7":
                    inReportMenu = false;
                    break;
                default:
                    System.out.println("\n✗ Invalid choice!");
            }
        }
    }
}
