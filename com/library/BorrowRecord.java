package com.library;

import java.time.LocalDate;;
import java.time.temporal.ChronoUnit;

public class BorrowRecord {
    
    private String borrowId;
    private String bookIsbn;
    private String memberId;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fineAmount;

    private static final double FINE_PER_DAY = 5.0;

    // Constructor
    public BorrowRecord(String borrowId, String bookIsbn, String memberId, 
                       LocalDate borrowDate, LocalDate dueDate) {
        this.borrowId = borrowId;
        this.bookIsbn = bookIsbn;
        this.memberId = memberId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.fineAmount = 0.0;
    }

    // Getters
    public String getBorrowId() {
        return borrowId;
    }

    public String getBookIsbn() {
        return bookIsbn;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public double getFineAmount() {
        return fineAmount;
    }

    // Setters
    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void setFineAmount(double fineAmount) {
        this.fineAmount = fineAmount;
    }

    // Business Logic
    public boolean isOverdue() {
        if (returnDate == null) {
            return LocalDate.now().isAfter(dueDate);
        }
        return returnDate.isAfter(dueDate);
    }

    public long getOverdueDays() {
        LocalDate checkDate = (returnDate != null) ? returnDate : LocalDate.now();
        if (checkDate.isAfter(dueDate)) {
            return ChronoUnit.DAYS.between(dueDate, checkDate);
        }
        return 0;
    }

    public double calculateFine() {
        long overdueDays = getOverdueDays();
        if (overdueDays > 0) {
            return overdueDays * FINE_PER_DAY;
        }
        return 0.0;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void displayInfo() {
        System.out.println("\n" + "-".repeat(70));
        System.out.printf("Borrow ID: %s\n", borrowId);
        System.out.printf("Book ISBN: %s\n", bookIsbn);
        System.out.printf("Member ID: %s\n", memberId);
        System.out.printf("Borrowed: %s | Due: %s\n", borrowDate, dueDate);
        System.out.printf("Returned: %s\n", returnDate != null ? returnDate : "NOT RETURNED");
        if (isOverdue()) {
            System.out.printf("Status: OVERDUE (%d days) | Fine: ₹%.2f\n", getOverdueDays(), calculateFine());
        } else {
            System.out.printf("Status: %s\n", isReturned() ? "RETURNED ON TIME" : "ACTIVE");
        }
        System.out.println("-".repeat(70));
    }

    @Override
    public String toString() {
        return String.format("BorrowRecord{id='%s', isbn='%s', memberId='%s', borrowed=%s, due=%s, returned=%s, fine=%.2f}",
                borrowId, bookIsbn, memberId, borrowDate, dueDate, returnDate, fineAmount);
    }

}
