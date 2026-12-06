package org.example;

/**
 * The Operating Status is the current state of a Charge Point.
 */
public enum OperatingStatus {
    AVAILABLE("available"),
    OCCUPIED("occupied"),
    OUT_OF_ORDER("out of order");

    private final String text;

    OperatingStatus(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text;
    }
}
