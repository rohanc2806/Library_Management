package com.library;
import java.time.LocalDate;


public class Member {
    private String memberId;
    private String name;
    private String email;
    private String phone;
    private LocalDate joinDate;
    private boolean isActive;


    // Constructor
    public Member(String memberId, String name, String email, String phone) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.joinDate = LocalDate.now();
        this.isActive = true;
    }

    // Getters
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public boolean isActive() {
        return isActive;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Business Logic
    public void deactivate() {
        this.isActive = false;
    }

    public void activate() {
        this.isActive = true;
    }

    public void displayInfo() {
        System.out.println("\n" + "=".repeat(70));
        System.out.printf("Member ID: %s\n", memberId);
        System.out.printf("Name: %s\n", name);
        System.out.printf("Email: %s\n", email);
        System.out.printf("Phone: %s\n", phone);
        System.out.printf("Join Date: %s\n", joinDate);
        System.out.printf("Status: %s\n", isActive ? "ACTIVE" : "INACTIVE");
        System.out.println("=".repeat(70));
    }

    @Override
    public String toString() {
        return String.format("Member{id='%s', name='%s', email='%s', phone='%s', joinDate=%s, active=%b}",
                memberId, name, email, phone, joinDate, isActive);
    }

}
