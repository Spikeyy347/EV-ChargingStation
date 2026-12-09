package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * A Charging Session is the process from the start to the end of charging a Vehicle at a Charge Point.
 * It records Charging Station, Charge Point, Charging Mode, Charging Time and Charged Energy
 * and uses the Prices valid at its start.
 */
public class ChargingSession {

    private final String chargingSessionId;
    private final String customerEmail;
    private final ChargingStation chargingStation;
    private final ChargePoint chargePoint;
    private final ChargingMode chargingMode;
    private final BigDecimal energyPrice;
    private final BigDecimal parkingPrice;
    private final LocalDateTime startTime;
    private LocalDateTime endTime;
    private BigDecimal chargedEnergy = BigDecimal.ZERO;

    /**
     * Starts a Charging Session. The Prices of the Charging Station that are valid now
     * are stored, so that later Price changes do not affect this Charging Session.
     */
    public ChargingSession(String chargingSessionId, String customerEmail, ChargingStation chargingStation,
                           ChargePoint chargePoint, LocalDateTime startTime) {
        this.chargingSessionId = chargingSessionId;
        this.customerEmail = customerEmail;
        this.chargingStation = chargingStation;
        this.chargePoint = chargePoint;
        this.chargingMode = chargePoint.getChargingMode();
        this.energyPrice = chargingStation.getEnergyPrice(chargingMode);
        this.parkingPrice = chargingStation.getParkingPrice(chargingMode);
        this.startTime = startTime;
    }

    /**
     * Ends the Charging Session with the Charged Energy in kWh.
     */
    public ChargingSession end(LocalDateTime endTime, BigDecimal chargedEnergy) {
        if(endTime == null || endTime.isBefore(startTime)){
            throw new IllegalArgumentException("The end of ChargingSession end time cannot be before its starting time");
        }
        if(chargedEnergy == null || chargedEnergy.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("The chargedEnergy cannot be negative");
        }
        this.endTime = endTime;
        this.chargedEnergy = chargedEnergy;
        return this;
    }

    public boolean isEnded() {
        return endTime != null;
    }

    public boolean belongsTo(String customerEmail) {
        return this.customerEmail.equalsIgnoreCase(customerEmail);
    }

    public String getChargingSessionId() {
        return chargingSessionId;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public ChargingStation getChargingStation() {
        return chargingStation;
    }

    public ChargePoint getChargePoint() {
        return chargePoint;
    }

    public ChargingMode getChargingMode() {
        return chargingMode;
    }

    /** Energy Price (EUR per kWh) valid at the start of the Charging Session. */
    public BigDecimal getEnergyPrice() {
        return energyPrice;
    }

    /** Parking Price (EUR per minute) valid at the start of the Charging Session. */
    public BigDecimal getParkingPrice() {
        return parkingPrice;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    /** Charged Energy in kWh. */
    public BigDecimal getChargedEnergy() {
        return chargedEnergy;
    }

    /** Charging Time in minutes. */
    public long getChargingTime() {
        return Duration.between(startTime, endTime).toMinutes();
    }

    /** Charged Energy x Energy Price, in EUR. */
    public BigDecimal calculateEnergyCosts() {
        return chargedEnergy.multiply(energyPrice).setScale(2, RoundingMode.HALF_UP);
    }

    /** Charging Time x Parking Price, in EUR. */
    public BigDecimal calculateParkingCosts() {
        return BigDecimal.valueOf(getChargingTime()).multiply(parkingPrice).setScale(2, RoundingMode.HALF_UP);
    }

    /** US30: Charging Session Costs = Energy Costs + Parking Costs, in EUR. */
    public BigDecimal calculateChargingSessionCosts() {
        return calculateEnergyCosts().add(calculateParkingCosts());
    }


    @Override
    public String toString() {
        String text = "Charging Session '" + chargingSessionId + "' of " + customerEmail
                + " at " + chargingStation.getName() + ", Charge Point " + chargePoint.getChargePointId()
                + " (" + chargingMode + ")";
        if (!isEnded()) {
            return text + ", running since " + startTime;
        }
        return text + ": " + chargedEnergy + " kWh x " + energyPrice + " EUR/kWh + "
                + getChargingTime() + " min x " + parkingPrice + " EUR/min = "
                + calculateChargingSessionCosts() + " EUR";
    }
}
