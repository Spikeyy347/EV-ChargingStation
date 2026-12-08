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

    /**
     * Converts text into an Operating Status
     */

    public static OperatingStatus fromText(String text){
        if(text.equals("available")){
            return AVAILABLE;
        }
        if(text.equals("occupied")){
            return OCCUPIED;
        }
        if(text.equals("out of order")){
            return OUT_OF_ORDER;
        }
        throw new IllegalArgumentException("The operating Status '" +
                "' is not valid");
    }


}
