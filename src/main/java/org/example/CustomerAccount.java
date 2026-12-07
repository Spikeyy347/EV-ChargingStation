package org.example;

import java.math.BigDecimal;

/**
 * As Customer, I want to register a Customer Account, so that I become a Customer
 * and am allowed to charge my Vehicle in the Charging Network.
 */
public class CustomerAccount {

    private String name;
    private String email;
    private String password;
    private BigDecimal balance = BigDecimal.ZERO;

    public CustomerAccount(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
    }

    public String getName() {
        return name;
    }

    public CustomerAccount setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The name of a Customer is missing");
        }
        this.name = name;
        return this;
    }


    public final CustomerAccount setEmail(String email) { // final: cannot be overridden by a subclass
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("The email address of a Customer is missing");
        }
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("The email address '" + email + "' is not valid");
        }
        this.email = email;
        return this;
    }

    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public String getEmail() {
        return email;
    }

    public CustomerAccount setPassword(String password) {
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("The Password of a Customer Account is missing");
        }
        this.password = password;
        return this;
    }


    public boolean hasPassword(String password) {
        return this.password.equals(password);
    }

    public BigDecimal getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "Customer Account of '" + name + "' (" + email + ") with Balance " + balance + " €";
    }
}
