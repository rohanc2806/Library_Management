package com.library;

import com.google.gson.*;
import com.library.utils.DateUtils;
import com.library.utils.IdGenerator;

import java.io.*;
import java.time.LocalDate;
import java.util.*;


public class Library {
     private List<Book> books;
    private List<Member> members;
    private List<BorrowRecord> borrowRecords;

    private static final String BOOKS_FILE = "data/books.json";
    private static final String MEMBERS_FILE = "data/members.json";
    private static final String BORROW_RECORDS_FILE = "data/borrow_records.json";

    private Gson gson;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.borrowRecords = new ArrayList<>();
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        loadFromFiles();
    }

    // ========== BOOK MANAGEMENT ==========
    public void addBook(Book book) {
        if (findBook(book.getIsbn()) == null) {
            books.add(book);
            System.out.println("\n✓ Book added successfully: " + book.getTitle());
            saveToFiles();
        } else {
            System.out.println("\n✗ Book with ISBN " + book.getIsbn() + " already exists!");
        }
    }

    public Book findBook(String isbn) {
        return books.stream()
                .filter(b -> b.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    public boolean removeBook(String isbn) {
        Book book = findBook(isbn);
        if (book != null && book.getAvailableCopies() == book.getTotalCopies()) {
            books.remove(book);
            System.out.println("\n✓ Book removed successfully!");
            saveToFiles();
            return true;
        } else {
            System.out.println("\n✗ Cannot remove book. Either not found or copies are still borrowed.");
            return false;
        }
    }

    public boolean updateBook(String isbn, Book newBook) {
        int index = -1;
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getIsbn().equals(isbn)) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            books.set(index, newBook);
            System.out.println("\n✓ Book updated successfully!");
            saveToFiles();
            return true;
        }
        System.out.println("\n✗ Book not found!");
        return false;
    }

    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("\n✗ No books in library!");
            return;
        }
        System.out.println("\n" + "=".repeat(100));
        System.out.println("LIBRARY BOOKS");
        System.out.println("=".repeat(100));
        books.forEach(Book::displayInfo);
    }

    // ========== MEMBER MANAGEMENT ==========
    public void registerMember(Member member) {
        if (findMember(member.getMemberId()) == null) {
            members.add(member);
            System.out.println("\n✓ Member registered successfully!");
            System.out.println("Member ID: " + member.getMemberId());
            saveToFiles();
        } else {
            System.out.println("\n✗ Member with ID " + member.getMemberId() + " already exists!");
        }
    }

    public Member findMember(String memberId) {
        return members.stream()
                .filter(m -> m.getMemberId().equals(memberId))
                .findFirst()
                .orElse(null);
    }

    public boolean deactivateMember(String memberId) {
        Member member = findMember(memberId);
        if (member != null) {
            member.deactivate();
            System.out.println("\n✓ Member deactivated successfully!");
            saveToFiles();
            return true;
        }
        System.out.println("\n✗ Member not found!");
        return false;
    }

    public void viewAllMembers() {
        if (members.isEmpty()) {
            System.out.println("\n✗ No members registered!");
            return;
        }
        System.out.println("\n" + "=".repeat(100));
        System.out.println("LIBRARY MEMBERS");
        System.out.println("=".repeat(100));
        members.forEach(Member::displayInfo);
    }

    // ========== BORROW/RETURN MANAGEMENT ==========
    public boolean borrowBook(String bookIsbn, String memberId) {
        Book book = findBook(bookIsbn);
        Member member = findMember(memberId);

        if (book == null) {
            System.out.println("\n✗ Book not found!");
            return false;
        }
        if (member == null) {
            System.out.println("\n✗ Member not found!");
            return false;
        }
        if (!member.isActive()) {
            System.out.println("\n✗ Member is inactive!");
            return false;
        }
        if (!book.isAvailable()) {
            System.out.println("\n✗ Book is not available (all copies borrowed)!");
            return false;
        }

        // Create borrow record
        String borrowId = IdGenerator.generateBorrowId();
        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(14); // 2 weeks

        BorrowRecord record = new BorrowRecord(borrowId, bookIsbn, memberId, borrowDate, dueDate);
        borrowRecords.add(record);

        // Update book availability
        book.decreaseAvailable();

        System.out.println("\n✓ Book borrowed successfully!");
        System.out.println("Borrow ID: " + borrowId);
        System.out.println("Due Date: " + dueDate);

        saveToFiles();
        return true;
    }

    public boolean returnBook(String borrowId) {
        BorrowRecord record = findBorrowRecord(borrowId);

        if (record == null) {
            System.out.println("\n✗ Borrow record not found!");
            return false;
        }
        if (record.isReturned()) {
            System.out.println("\n✗ Book already returned!");
            return false;
        }

        // Update record
        record.setReturnDate(LocalDate.now());
        double fine = record.calculateFine();
        record.setFineAmount(fine);

        // Update book availability
        Book book = findBook(record.getBookIsbn());
        if (book != null) {
            book.increaseAvailable();
        }

        System.out.println("\n✓ Book returned successfully!");
        if (fine > 0) {
            System.out.println("⚠ Fine Amount: ₹" + String.format("%.2f", fine) + " (Overdue by " + record.getOverdueDays() + " days)");
        } else {
            System.out.println("✓ Returned on time! No fine.");
        }

        saveToFiles();
        return true;
    }

    public BorrowRecord findBorrowRecord(String borrowId) {
        return borrowRecords.stream()
                .filter(br -> br.getBorrowId().equals(borrowId))
                .findFirst()
                .orElse(null);
    }

    // ========== REPORTING ==========
    public void viewBorrowHistory() {
        if (borrowRecords.isEmpty()) {
            System.out.println("\n✗ No borrow records!");
            return;
        }
        System.out.println("\n" + "=".repeat(100));
        System.out.println("BORROW HISTORY");
        System.out.println("=".repeat(100));
        borrowRecords.forEach(BorrowRecord::displayInfo);
    }

    public void viewOverdueBooks() {
        List<BorrowRecord> overdueRecords = borrowRecords.stream()
                .filter(br -> !br.isReturned() && br.isOverdue())
                .toList();

        if (overdueRecords.isEmpty()) {
            System.out.println("\n✓ No overdue books!");
            return;
        }

        System.out.println("\n" + "=".repeat(100));
        System.out.println("OVERDUE BOOKS");
        System.out.println("=".repeat(100));
        overdueRecords.forEach(BorrowRecord::displayInfo);
    }

    public void viewMembersWithFines() {
        List<BorrowRecord> fineRecords = borrowRecords.stream()
                .filter(br -> br.isOverdue() && br.calculateFine() > 0)
                .toList();

        if (fineRecords.isEmpty()) {
            System.out.println("\n✓ No members with pending fines!");
            return;
        }

        System.out.println("\n" + "=".repeat(100));
        System.out.println("MEMBERS WITH PENDING FINES");
        System.out.println("=".repeat(100));
        fineRecords.forEach(BorrowRecord::displayInfo);
    }

    public boolean payFine(String borrowId, double amount) {
        BorrowRecord record = findBorrowRecord(borrowId);

        if (record == null) {
            System.out.println("\n✗ Borrow record not found!");
            return false;
        }

        double fine = record.calculateFine();
        if (fine <= 0) {
            System.out.println("\n✗ No fine on this record!");
            return false;
        }

        if (amount >= fine) {
            record.setFineAmount(0.0);
            System.out.println("\n✓ Fine paid! Amount: ₹" + String.format("%.2f", fine));
            if (amount > fine) {
                System.out.println("Change: ₹" + String.format("%.2f", amount - fine));
            }
        } else {
            record.setFineAmount(fine - amount);
            System.out.println("\n✓ Partial payment received! Amount: ₹" + String.format("%.2f", amount));
            System.out.println("Remaining: ₹" + String.format("%.2f", fine - amount));
        }

        saveToFiles();
        return true;
    }

    public void displayStatistics() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("LIBRARY STATISTICS");
        System.out.println("=".repeat(70));
        System.out.printf("Total Books: %d\n", books.size());
        int totalAvailable = books.stream().mapToInt(Book::getAvailableCopies).sum();
        int totalBorrowed = books.stream().mapToInt(b -> b.getTotalCopies() - b.getAvailableCopies()).sum();
        System.out.printf("Available Copies: %d\n", totalAvailable);
        System.out.printf("Borrowed Copies: %d\n", totalBorrowed);
        System.out.printf("Total Members: %d\n", members.size());
        long activeMembers = members.stream().filter(Member::isActive).count();
        System.out.printf("Active Members: %d\n", activeMembers);
        System.out.println("=".repeat(70));
    }

    // ========== FILE PERSISTENCE ==========
    private void saveToFiles() {
        saveBooks();
        saveMembers();
        saveBorrowRecords();
    }

    private void loadFromFiles() {
        loadBooks();
        loadMembers();
        loadBorrowRecords();
    }

    private void saveBooks() {
        try (FileWriter writer = new FileWriter(BOOKS_FILE)) {
            gson.toJson(books, writer);
        } catch (IOException e) {
            System.err.println("Error saving books: " + e.getMessage());
        }
    }

    private void loadBooks() {
        try (FileReader reader = new FileReader(BOOKS_FILE)) {
            JsonElement element = JsonParser.parseReader(reader);
            if (element.isJsonArray()) {
                JsonArray array = element.getAsJsonArray();
                for (JsonElement item : array) {
                    JsonObject obj = item.getAsJsonObject();
                    Book book = new Book(
                            obj.get("isbn").getAsString(),
                            obj.get("title").getAsString(),
                            obj.get("author").getAsString(),
                            obj.get("category").getAsString(),
                            obj.get("totalCopies").getAsInt(),
                            obj.get("price").getAsDouble()
                    );
                    // Set available copies
                    java.lang.reflect.Field field = Book.class.getDeclaredField("availableCopies");
                    field.setAccessible(true);
                    field.setInt(book, obj.get("availableCopies").getAsInt());
                    books.add(book);
                }
            }
        } catch (IOException | NoSuchFieldException | IllegalAccessException e) {
            // File doesn't exist yet, that's okay
        }
    }

    private void saveMembers() {
        try (FileWriter writer = new FileWriter(MEMBERS_FILE)) {
            gson.toJson(members, writer);
        } catch (IOException e) {
            System.err.println("Error saving members: " + e.getMessage());
        }
    }

    private void loadMembers() {
        try (FileReader reader = new FileReader(MEMBERS_FILE)) {
            JsonElement element = JsonParser.parseReader(reader);
            if (element.isJsonArray()) {
                JsonArray array = element.getAsJsonArray();
                for (JsonElement item : array) {
                    JsonObject obj = item.getAsJsonObject();
                    Member member = new Member(
                            obj.get("memberId").getAsString(),
                            obj.get("name").getAsString(),
                            obj.get("email").getAsString(),
                            obj.get("phone").getAsString()
                    );
                    java.lang.reflect.Field joinDateField = Member.class.getDeclaredField("joinDate");
                    joinDateField.setAccessible(true);
                    joinDateField.set(member, LocalDate.parse(obj.get("joinDate").getAsString()));

                    java.lang.reflect.Field activeField = Member.class.getDeclaredField("isActive");
                    activeField.setAccessible(true);
                    activeField.setBoolean(member, obj.get("isActive").getAsBoolean());

                    members.add(member);
                }
            }
        } catch (IOException | NoSuchFieldException | IllegalAccessException e) {
            // File doesn't exist yet, that's okay
        }
    }

    private void saveBorrowRecords() {
        try (FileWriter writer = new FileWriter(BORROW_RECORDS_FILE)) {
            JsonArray array = new JsonArray();
            for (BorrowRecord record : borrowRecords) {
                JsonObject obj = new JsonObject();
                obj.addProperty("borrowId", record.getBorrowId());
                obj.addProperty("bookIsbn", record.getBookIsbn());
                obj.addProperty("memberId", record.getMemberId());
                obj.addProperty("borrowDate", record.getBorrowDate().toString());
                obj.addProperty("dueDate", record.getDueDate().toString());
                obj.addProperty("returnDate", record.getReturnDate() != null ? record.getReturnDate().toString() : null);
                obj.addProperty("fineAmount", record.getFineAmount());
                array.add(obj);
            }
            gson.toJson(array, writer);
        } catch (IOException e) {
            System.err.println("Error saving borrow records: " + e.getMessage());
        }
    }

    private void loadBorrowRecords() {
        try (FileReader reader = new FileReader(BORROW_RECORDS_FILE)) {
            JsonElement element = JsonParser.parseReader(reader);
            if (element.isJsonArray()) {
                JsonArray array = element.getAsJsonArray();
                for (JsonElement item : array) {
                    JsonObject obj = item.getAsJsonObject();
                    BorrowRecord record = new BorrowRecord(
                            obj.get("borrowId").getAsString(),
                            obj.get("bookIsbn").getAsString(),
                            obj.get("memberId").getAsString(),
                            LocalDate.parse(obj.get("borrowDate").getAsString()),
                            LocalDate.parse(obj.get("dueDate").getAsString())
                    );

                    if (obj.has("returnDate") && !obj.get("returnDate").isJsonNull()) {
                        record.setReturnDate(LocalDate.parse(obj.get("returnDate").getAsString()));
                    }

                    record.setFineAmount(obj.get("fineAmount").getAsDouble());
                    borrowRecords.add(record);
                }
            }
        } catch (IOException | NoSuchFieldException | IllegalAccessException e) {
            // File doesn't exist yet, that's okay
        }
    }
}
