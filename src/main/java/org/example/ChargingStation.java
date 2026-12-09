package org.example;

import java.math.BigDecimal;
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
    private BigDecimal energyPriceAC = BigDecimal.ZERO;
    private BigDecimal energyPriceDC = BigDecimal.ZERO;
    private BigDecimal parkingPriceAC = BigDecimal.ZERO;
    private BigDecimal parkingPriceDC = BigDecimal.ZERO;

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

    public BigDecimal getEnergyPriceAC(){
        return energyPriceAC;
    }

    public BigDecimal getEnergyPriceDC(){
        return energyPriceDC;
    }

    public BigDecimal getParkingPriceAC(){
        return parkingPriceAC;
    }

    public BigDecimal getParkingPriceDC(){
        return parkingPriceDC;
    }

    /**
     * US09: sets the four Prices of this Charging Station.
     * Energy Prices are in EUR per kWh, Parking Prices are in EUR per minute.
     */

    public void setPrices(BigDecimal energyPriceAC, BigDecimal energyPriceDC, BigDecimal parkingPriceAC,
                          BigDecimal parkingPriceDC){
        if(energyPriceAC.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("A Price must not be negative");
        }
        if(energyPriceDC.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("A Price must not be negative");
        }
        if(parkingPriceAC.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("A Price must not be negative");
        }
        if(parkingPriceDC.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("A Price must not be negative");
        }

        this.energyPriceAC = energyPriceAC;
        this.energyPriceDC = energyPriceDC;
        this.parkingPriceAC = parkingPriceAC;
        this.parkingPriceDC = parkingPriceDC;
    }



    /**
     * US30: the Energy Price (EUR per kWh) for the given Charging Mode.
     */
    public BigDecimal getEnergyPrice(ChargingMode chargingMode) {
        return chargingMode == ChargingMode.AC ? energyPriceAC : energyPriceDC;
    }

    /**
     * US30: the Parking Price (EUR per minute) for the given Charging Mode.
     */
    public BigDecimal getParkingPrice(ChargingMode chargingMode) {
        return chargingMode == ChargingMode.AC ? parkingPriceAC : parkingPriceDC;
    }

    public List<ChargePoint> getChargePoints() {
        return List.copyOf(chargePoints);
    }

    /**
     * US26: the Charge Points of this Charging Station whose Operating Status is available.
     */
    public List<ChargePoint> getAvailableChargePoints() {
        return chargePoints.stream()
                .filter(ChargePoint::isAvailable)
                .toList();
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
