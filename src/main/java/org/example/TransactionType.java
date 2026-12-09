package org.example;

/**
 * US17, US32: the kind of a Transaction on a Customer Account.
 */
public enum TransactionType {
    TOP_UP("Top-up"),
    CHARGING_SESSION("Charging Session");

    private final String text;

    TransactionType(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text;
    }
}
