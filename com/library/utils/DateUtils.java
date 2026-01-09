package com.library.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateUtils {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static LocalDate parseDate(String dateString) {
        try {
            return LocalDate.parse(dateString, formatter);
        } catch (Exception e) {
            return null;
        }
    }

    public static String formatDate(LocalDate date) {
        return date.format(formatter);
    }

    public static LocalDate getDateAfterDays(LocalDate startDate, int days) {
        return startDate.plusDays(days);
    }

    public static long getDaysBetween(LocalDate startDate, LocalDate endDate) {
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    public static boolean isValidDate(String dateString) {
        try {
            LocalDate.parse(dateString, formatter);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static LocalDate getTodayDate() {
        return LocalDate.now();
    }
}
