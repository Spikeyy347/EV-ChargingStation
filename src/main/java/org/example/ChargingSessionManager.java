package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Management class for all Charging Sessions (kept in memory only).
 */
public final class ChargingSessionManager {

    private static final ChargingSessionManager INSTANCE = new ChargingSessionManager();

    private final List<ChargingSession> chargingSessions = new ArrayList<>();
    private int numberOfStartedChargingSessions = 0;

    private ChargingSessionManager() {}
    public static ChargingSessionManager getInstance() {
        return INSTANCE;
    }

    /**
     * Starts a Charging Session of a registered Customer at a Charge Point.
     * The Prices valid now are stored in the Charging Session.
     *
     * @throws IllegalArgumentException if the Customer is not registered or the Charge Point does not exist
     */
    public ChargingSession startChargingSession(String customerEmail, String chargePointId, LocalDateTime startTime) {
        CustomerAccount customerAccount = CustomerAccountManager.getInstance().readRegisteredCustomerAccount(customerEmail);
        if(!customerAccount.hasPositiveBalance()){
            throw new IllegalArgumentException("The Balance of the Customer Account '"+ customerEmail +"' must be positive to start a Charging Session");
        }

        ChargingStationManager chargingStationManager = ChargingStationManager.getInstance();
        ChargingStation chargingStation = chargingStationManager.readChargingStationOfChargePoint(chargePointId);
        ChargePoint chargePoint = chargingStationManager.readChargePoint(chargePointId).orElseThrow();
        if(!chargePoint.isAvailable()){
            throw new IllegalArgumentException("The Charge Point '"+ chargePointId +"' is not available");
        }

        numberOfStartedChargingSessions++;
        ChargingSession chargingSession = new ChargingSession("SESSION-" + numberOfStartedChargingSessions,
                customerEmail, chargingStation, chargePoint, startTime);
        chargingSessions.add(chargingSession);
        chargePoint.setOperatingStatus(OperatingStatus.OCCUPIED);
        return chargingSession;
    }

    /**
     * Ends a Charging Session with the Charged Energy in kWh.
     *
     * @throws IllegalArgumentException if the Charging Session does not exist
     */
    public ChargingSession endChargingSession(String chargingSessionId, LocalDateTime endTime, BigDecimal chargedEnergy) {
        ChargingSession chargingSession = readChargingSession(chargingSessionId);
        if (chargingSession.isEnded()) {
            throw new IllegalArgumentException("The Charging Session '"+ chargingSessionId + "' has already ended");
        }
        chargingSession.end(endTime, chargedEnergy);
        chargingSession.getChargePoint().setOperatingStatus(OperatingStatus.AVAILABLE);
        CustomerAccountManager.getInstance().readRegisteredCustomerAccount(chargingSession.getCustomerEmail())
                .deductChargingSessionCosts(chargingSession.calculateChargingSessionCosts());
        return chargingSession;
    }


    /**
     * Reads a Charging Session of the given Customer.
     *
     * @throws IllegalArgumentException if the Charging Session does not exist
     *                                  or does not belong to the Customer
     */
    public ChargingSession readChargingSession(String customerEmail, String chargingSessionId) {
        ChargingSession chargingSession = readChargingSession(chargingSessionId);
        if (!chargingSession.belongsTo(customerEmail)) {
            throw new IllegalArgumentException(
                    "The Charging Session does not belong to the Customer '" + customerEmail + "'");
        }
        return chargingSession;
    }

    /**
     * US30: reads the Charging Session Costs of a Charging Session of the given Customer.
     *
     * @throws IllegalArgumentException if the Charging Session does not exist, does not belong
     *                                  to the Customer or has not ended yet
     */
    public BigDecimal readChargingSessionCosts(String customerEmail, String chargingSessionId) {
        ChargingSession chargingSession = readChargingSession(customerEmail, chargingSessionId);
        if (!chargingSession.isEnded()) {
            throw new IllegalArgumentException("The Charging Session has not ended yet");
        }
        return chargingSession.calculateChargingSessionCosts();
    }

    private ChargingSession readChargingSession(String chargingSessionId) {
        return chargingSessions.stream()
                .filter(chargingSession -> chargingSession.getChargingSessionId().equals(chargingSessionId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "The Charging Session '" + chargingSessionId + "' does not exist"));
    }

    /**
     * Removes all Charging Sessions, so that every scenario starts without Charging Sessions.
     */
    public ChargingSessionManager reset() {
        chargingSessions.clear();
        numberOfStartedChargingSessions = 0;
        return this;
    }


    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("Charging Sessions (" + chargingSessions.size() + ")");
        for (ChargingSession chargingSession : chargingSessions) {
            text.append(System.lineSeparator()).append("  - ").append(chargingSession);
        }
        return text.toString();
    }
}
