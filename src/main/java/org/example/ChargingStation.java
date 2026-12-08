package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * A Charging Station is a location of the Charging Network with one or more Charge Points.
 * Prices are defined per Charging Station and apply to all of its Charge Points.
 */
public class ChargingStation {

    public static final int MAXIMUM_NUMBER_OF_CHARGE_POINTS = 5;

    private String name;
    private String address;
    private final List<ChargePoint> chargePoints = new ArrayList<>();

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

    public List<ChargePoint> getChargePoints() {
        return List.copyOf(chargePoints);
    }

    /**
     * US06: counts the Charge Points of this Charging Station with the given Charging Mode.
     */
    public int countChargePoints(ChargingMode chargingMode) {
        return (int) chargePoints.stream()
                .filter(chargePoint -> chargePoint.getChargingMode() == chargingMode)
                .count();
    }

    /**
     * Adds a Charge Point to this Charging Station.
     * Use {@link ChargingStationManager#createChargePoint} to create a Charge Point,
     * because only the manager can check that its ID is unique in the whole Charging Network.
     */
    ChargingStation addChargePoint(ChargePoint chargePoint) {
        if (chargePoints.size() >= MAXIMUM_NUMBER_OF_CHARGE_POINTS) {
            throw new IllegalArgumentException("The Charging Station '" + name + "' already has the maximum of "
                    + MAXIMUM_NUMBER_OF_CHARGE_POINTS + " Charge Points");
        }
        chargePoints.add(chargePoint);
        return this;
    }

    @Override
    public String toString() {
        return "Charging Station '" + name + "' (" + address + ") with " + chargePoints.size() + " Charge Point(s)";
    }
}
