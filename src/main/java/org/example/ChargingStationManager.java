package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Management class for all Charging Stations of the Charging Network (kept in memory only).
 */
public final class ChargingStationManager {

    private static final ChargingStationManager INSTANCE = new ChargingStationManager();

    private final List<ChargingStation> chargingStations = new ArrayList<>();

    private ChargingStationManager() {}

    public static ChargingStationManager getInstance() {
        return INSTANCE;
    }

    /**
     * US01: creates a Charging Station and adds it to the Charging Network.
     *
     * @throws IllegalArgumentException if the name or address is missing,
     *                                  or a Charging Station with this name already exists
     */
    public ChargingStation createChargingStation(String name, String address) {
        ChargingStation chargingStation = new ChargingStation(name, address);
        if (readChargingStation(name).isPresent()) {
            throw new IllegalArgumentException("A Charging Station with the name '" + name + "' already exists");
        }
        chargingStations.add(chargingStation);
        return chargingStation;
    }

    /**
     * US02: reads all Charging Stations of the Charging Network, in the order they were created.
     * The returned list is read-only, so the Charging Network cannot be changed through it.
     */
    public List<ChargingStation> readChargingStations() {
        return List.copyOf(chargingStations);
    }

    /**
     * Reads the Charging Station with the given name (ignoring upper/lower case).
     */
    public Optional<ChargingStation> readChargingStation(String name) {
        return chargingStations.stream()
                .filter(chargingStation -> chargingStation.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    /**
     * US05: creates a Charge Point with the given Charging Mode at a Charging Station.
     *
     * @throws IllegalArgumentException if the Charging Station does not exist, the Charge Point ID
     *                                  already exists in the Charging Network, or the Charging Station
     *                                  already has the maximum number of Charge Points
     */
    public ChargePoint createChargePoint(String chargingStationName, String chargePointId, ChargingMode chargingMode) {
        ChargingStation chargingStation = readExistingChargingStation(chargingStationName);
        if (readChargePoint(chargePointId).isPresent()) {
            throw new IllegalArgumentException("A Charge Point with the ID '" + chargePointId + "' already exists");
        }
        ChargePoint chargePoint = new ChargePoint(chargePointId, chargingMode);
        chargingStation.addChargePoint(chargePoint);
        return chargePoint;
    }

    /**
     * US06: reads the Charge Points of a Charging Station, in the order they were created.
     *
     * @throws IllegalArgumentException if the Charging Station does not exist
     */
    public List<ChargePoint> readChargePoints(String chargingStationName) {
        return readExistingChargingStation(chargingStationName).getChargePoints();
    }

    /**
     * Reads the Charge Point with the given ID from any Charging Station of the Charging Network.
     */
    public Optional<ChargePoint> readChargePoint(String chargePointId) {
        return chargingStations.stream()
                .flatMap(chargingStation -> chargingStation.getChargePoints().stream())
                .filter(chargePoint -> chargePoint.getChargePointId().equalsIgnoreCase(chargePointId))
                .findFirst();
    }
    /**
     * Reads the Charging Station that the Charge Point with the given ID belongs to.
     *
     * @throws IllegalArgumentException if the Charge Point does not exist
     */
    public ChargingStation readChargingStationOfChargePoint(String chargePointId) {
        return chargingStations.stream()
                .filter(chargingStation -> chargingStation.getChargePoints().stream()
                        .anyMatch(chargePoint -> chargePoint.getChargePointId().equalsIgnoreCase(chargePointId)))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("The Charge Point '" + chargePointId + "' does not exist"));
    }

    /**
     * US13: sets the Operating Status of a Charge Point (available, occupied or out of order).
     */

    public void setOperatingSatus(String chargePointId, OperatingStatus operatingStatus){
        Optional<ChargePoint> chargePoint = readChargePoint(chargePointId);
        if (chargePoint.isEmpty()){
            throw new IllegalArgumentException("The Charge Point '" +chargePointId+ "' does not exist");
        }
        chargePoint.get().setOperatingStatus(operatingStatus);
    }


    /**
     * US09: sets the four Prices of a Charging Station.
     * The Prices are valid for all Charge Points of this Charging Station.
     */
    public void setPrices(String chargingStationName, BigDecimal energyPriceAC, BigDecimal energyPriceDC,
                          BigDecimal parkingPriceAC, BigDecimal parkingPriceDC){
        ChargingStation chargingStation = readExistingChargingStation(chargingStationName);
        chargingStation.setPrices(energyPriceAC,energyPriceDC,parkingPriceAC,parkingPriceDC);
    }


    /**
     * US11 / US26: reads the Network Status List with the currently valid Prices of each
     * Charging Station and the Operating Status of each of its Charge Points.
     */
    public NetworkStatusList readNetworkStatusList() {
        return new NetworkStatusList(chargingStations);
    }

    private ChargingStation readExistingChargingStation(String chargingStationName) {
        return readChargingStation(chargingStationName)
                .orElseThrow(() -> new IllegalArgumentException(
                        "The Charging Station '" + chargingStationName + "' does not exist"));
    }

    /**
     * Removes all Charging Stations, so that the Charging Network starts empty again.
     */
    public ChargingStationManager reset() {
        chargingStations.clear();
        return this;
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("Charging Network (" + chargingStations.size() + " Charging Stations)");
        for (ChargingStation chargingStation : chargingStations) {
            text.append(System.lineSeparator()).append("  - ").append(chargingStation);
        }
        return text.toString();
    }
}
