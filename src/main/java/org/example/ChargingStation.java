package org.example;

/**
 * A Charging Station is a location of the Charging Network with one or more Charge Points.
 * Prices are defined per Charging Station and apply to all of its Charge Points.
 */
public class ChargingStation {

    private String name;
    private String address;

    public ChargingStation(String name, String address) {
        setName(name);
        setAddress(address);
    }

    public String getName() {
        return name;
    }

    public ChargingStation setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The name of a Charging Station is missing");
        }
        this.name = name;
        return this;
    }

    public String getAddress() {
        return address;
    }

    public ChargingStation setAddress(String address) {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("The address of a Charging Station is missing");
        }
        this.address = address;
        return this;
    }

    @Override
    public String toString() {
        return "Charging Station '" + name + "' (" + address + ")";
    }
}
