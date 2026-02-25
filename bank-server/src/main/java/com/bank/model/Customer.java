package com.bank.model;

import java.time.LocalDate;

public class Customer {

    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;

    public Customer(String firstName, String lastName, LocalDate dateOfBirth) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
}