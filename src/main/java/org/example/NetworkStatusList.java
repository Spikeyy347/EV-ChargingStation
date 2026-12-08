package org.example;

import java.util.List;

/**
 * The Network Status List shows, for each Charging Station, the currently valid Prices
 * and the Operating Status of each of its Charge Points.
 * It can be read by the Owner (US11) and by Customers (US26) at any time.
 */
public class NetworkStatusList {

    private final List<ChargingStation> chargingStations;

    public NetworkStatusList(List<ChargingStation> chargingStations) {
        this.chargingStations = List.copyOf(chargingStations);
    }

    public List<ChargingStation> getChargingStations() {
        return chargingStations;
    }

    /**
     * @throws IllegalArgumentException if the Charging Station is not in the Network Status List
     */
    public ChargingStation getChargingStation(String chargingStationName) {
        return chargingStations.stream()
                .filter(chargingStation -> chargingStation.getName().equalsIgnoreCase(chargingStationName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "The Charging Station '" + chargingStationName + "' does not exist"));
    }

    /**
     * US26: the Charge Points of a Charging Station where a Customer can charge right now.
     */
    public List<ChargePoint> getAvailableChargePoints(String chargingStationName) {
        return getChargingStation(chargingStationName).getAvailableChargePoints();
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("Network Status List");
        for (ChargingStation chargingStation : chargingStations) {
            text.append(System.lineSeparator())
                    .append(chargingStation.getName()).append(" (").append(chargingStation.getAddress()).append(")")
                    .append(System.lineSeparator())
                    .append("  Prices: Energy AC ").append(chargingStation.getEnergyPriceAC()).append(" EUR/kWh, ")
                    .append("Energy DC ").append(chargingStation.getEnergyPriceDC()).append(" EUR/kWh, ")
                    .append("Parking AC ").append(chargingStation.getParkingPriceAC()).append(" EUR/min, ")
                    .append("Parking DC ").append(chargingStation.getParkingPriceDC()).append(" EUR/min");
            for (ChargePoint chargePoint : chargingStation.getChargePoints()) {
                text.append(System.lineSeparator())
                        .append("    - ").append(chargePoint.getChargePointId())
                        .append(" (").append(chargePoint.getChargingMode()).append("): ")
                        .append(chargePoint.getOperatingStatus());
            }
        }
        return text.toString();
    }
}
