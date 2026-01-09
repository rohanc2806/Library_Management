package com.library.utils;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {
     private static AtomicInteger bookCounter = new AtomicInteger(1000);
    private static AtomicInteger memberCounter = new AtomicInteger(1000);
    private static AtomicInteger borrowCounter = new AtomicInteger(1000);

    public static String generateBookIsbn() {
        return "ISBN-" + bookCounter.incrementAndGet();
    }

    public static String generateMemberId() {
        return "LIB" + String.format("%06d", memberCounter.incrementAndGet());
    }

    public static String generateBorrowId() {
        return "BOR" + String.format("%06d", borrowCounter.incrementAndGet());
    }

    public static String generateUUID() {
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    // Reset counters for testing
    public static void resetCounters() {
        bookCounter.set(1000);
        memberCounter.set(1000);
        borrowCounter.set(1000);
    }
}
