package org.example;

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
        if (getChargingStation(name).isPresent()) {
            throw new IllegalArgumentException("A Charging Station with the name '" + name + "' already exists");
        }
        chargingStations.add(chargingStation);
        return chargingStation;
    }

    public List<ChargingStation> getChargingStations() {
        return List.copyOf(chargingStations);
    }

    public Optional<ChargingStation> getChargingStation(String name) {
        return chargingStations.stream()
                .filter(chargingStation -> chargingStation.getName().equalsIgnoreCase(name))
                .findFirst();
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
