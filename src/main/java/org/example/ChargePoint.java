package org.example;

/**
 * A Charge Point is a single charging bay at a Charging Station where exactly one Vehicle
 * can be charged at a time. Each Charge Point has one Charging Mode and one Operating Status.
 */
public class ChargePoint {

    private final String chargePointId;
    private ChargingMode chargingMode;
    private OperatingStatus operatingStatus = OperatingStatus.AVAILABLE;

    public ChargePoint(String chargePointId, ChargingMode chargingMode) {
        if (chargePointId == null || chargePointId.isBlank()) {
            throw new IllegalArgumentException("The ID of a Charge Point is missing");
        }
        this.chargePointId = chargePointId;
        setChargingMode(chargingMode);
    }

    public String getChargePointId() {
        return chargePointId;
    }

    public ChargingMode getChargingMode() {
        return chargingMode;
    }

    public ChargePoint setChargingMode(ChargingMode chargingMode) {
        if (chargingMode == null) {
            throw new IllegalArgumentException("The Charging Mode of a Charge Point is missing");
        }
        this.chargingMode = chargingMode;
        return this;
    }

    public OperatingStatus getOperatingStatus() {
        return operatingStatus;
    }

    public ChargePoint setOperatingStatus(OperatingStatus operatingStatus) {
        this.operatingStatus = operatingStatus;
        return this;
    }

    public boolean isAvailable() {
        return operatingStatus == OperatingStatus.AVAILABLE;
    }

    @Override
    public String toString() {
        return "Charge Point '" + chargePointId + "' (" + chargingMode + ", " + operatingStatus + ")";
    }
}
