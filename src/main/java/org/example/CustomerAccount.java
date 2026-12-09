package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * US20: As Customer, I want to register a Customer Account, so that I become a Customer
 * and am allowed to charge my Vehicle in the Charging Network.
 * US21: As Customer, I want to read my Customer Account,
 * so that I can verify that my registration data is correct.
 * US17, US32: the Customer Account keeps the Transaction History (Top-ups and Charging Sessions).
 */
public class CustomerAccount {

    /** US21: the Password is never shown in plain text, only as this mask. */
    public static final String MASKED_PASSWORD = "********";

    private String name;
    private String email;
    private String password;
    private BigDecimal balance = BigDecimal.ZERO;
    private final List<Transaction> transactions = new ArrayList<>();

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


    /**
     * US21: the Password as it is shown to the Customer (always masked,
     * the same length for every Password so that nothing about it is revealed).
     */
    public String getMaskedPassword() {
        return MASKED_PASSWORD;
    }

    public boolean hasPassword(String password) {
        return this.password.equals(password);
    }

    public BigDecimal getBalance() {
        return balance;
    }

    /**
     * US24: tops up the balance (prepaid), so that the Customer can pay for Charging Sessions
     */

    public void topUp(BigDecimal amount) {
        topUp(amount, LocalDateTime.now());
    }

    /**
     * US24, US32: tops up the balance at the given date and records the Top-up in the Transaction History.
     */
    public void topUp(BigDecimal amount, LocalDateTime date) {
        if( amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException(("The Top-up amount must be greater than 0"));
        }
        balance = balance.add(amount);
        transactions.add(Transaction.ofTopUp(date, amount));
    }
    /**
     * US29: a Charging Session can only be started with a positive Balance (prepaid).
     */
    public boolean hasPositiveBalance() {
        return balance.compareTo(BigDecimal.ZERO) > 0;
    }

    /**
     * US29: deducts the Charging Session Costs from the Balance after the Charging Session has ended.
     */
    public void deductChargingSessionCosts(BigDecimal chargingSessionCosts) {
        balance = balance.subtract(chargingSessionCosts);
    }

    /**
     * US29, US32: deducts the Charging Session Costs of an ended Charging Session from the Balance
     * and records it in the Transaction History.
     */
    public void payChargingSession(ChargingSession chargingSession) {
        deductChargingSessionCosts(chargingSession.calculateChargingSessionCosts());
        transactions.add(Transaction.ofChargingSession(chargingSession));
    }

    /**
     * US17, US32: the Transaction History, i.e. all Transactions sorted by date (oldest first).
     */
    public List<Transaction> getTransactionHistory() {
        return transactions.stream()
                .sorted(Comparator.comparing(Transaction::getDate))
                .toList();
    }


    @Override
    public String toString() {
        return "Customer Account of '" + name + "' (" + email + ") with Balance " + balance + " €";
    }
}
