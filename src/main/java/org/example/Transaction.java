package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * A Transaction is a single entry on the Customer Account that changes the Balance:
 * a Top-up (+) or Charging Session Costs (-).
 */
public class Transaction {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final LocalDateTime date;
    private final TransactionType transactionType;
    private final BigDecimal amount;
    private final ChargingSession chargingSession;

    private Transaction(LocalDateTime date, TransactionType transactionType, BigDecimal amount,
                        ChargingSession chargingSession) {
        this.date = date;
        this.transactionType = transactionType;
        this.amount = amount;
        this.chargingSession = chargingSession;
    }

    /** A Top-up adds the amount to the Balance. */
    public static Transaction ofTopUp(LocalDateTime date, BigDecimal amount) {
        return new Transaction(date, TransactionType.TOP_UP, amount, null);
    }

    /** An ended Charging Session reduces the Balance by its Charging Session Costs. */
    public static Transaction ofChargingSession(ChargingSession chargingSession) {
        return new Transaction(chargingSession.getEndTime(), TransactionType.CHARGING_SESSION,
                chargingSession.calculateChargingSessionCosts().negate(), chargingSession);
    }

    public LocalDateTime getDate() {
        return date;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    /** Positive for a Top-up, negative for Charging Session Costs, in EUR. */
    public BigDecimal getAmount() {
        return amount;
    }

    /** The Charging Session of this Transaction, or null for a Top-up. */
    public ChargingSession getChargingSession() {
        return chargingSession;
    }

    public boolean isChargingSession() {
        return transactionType == TransactionType.CHARGING_SESSION;
    }

    @Override
    public String toString() {
        String text = date.format(DATE_FORMAT) + "  " + transactionType + "  "
                + (amount.signum() > 0 ? "+" : "") + amount + " EUR";
        if (!isChargingSession()) {
            return text;
        }
        return text + "  (" + chargingSession.getChargingStation().getName()
                + ", Charge Point " + chargingSession.getChargePoint().getChargePointId()
                + ", " + chargingSession.getChargingMode()
                + ", " + chargingSession.getChargingTime() + " min"
                + ", " + chargingSession.getChargedEnergy() + " kWh)";
    }
}
