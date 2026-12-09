package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for E11 - Charge Vehicle.
 * "the Charging Session" always means the Charging Session started in the current scenario.
 */
public class ChargingSessionSteps {

    private final ChargingSessionManager chargingSessionManager = ChargingSessionManager.getInstance();
    private ChargingSession chargingSession;
    private ChargingSession readChargingSession;
    private BigDecimal chargingSessionCosts;
    private IllegalArgumentException readError;
    private IllegalArgumentException startError;
    private IllegalArgumentException endError;

    // ---------- Given ----------

    @Given("the Customer {string} has started a Charging Session at the Charge Point {string} at {dateTime}")
    public void theCustomerHasStartedAChargingSession(String customerEmail, String chargePointId, LocalDateTime startTime) {
        chargingSession = chargingSessionManager.startChargingSession(customerEmail, chargePointId, startTime);
    }

    @Given("the Charging Session has ended at {dateTime} with {bigdecimal} kWh Charged Energy")
    public void theChargingSessionHasEnded(LocalDateTime endTime, BigDecimal chargedEnergy) {
        chargingSessionManager.endChargingSession(chargingSession.getChargingSessionId(), endTime, chargedEnergy);
    }

    @Given("the Customer {string} has charged {bigdecimal} kWh at the Charge Point {string} from {dateTime} to {dateTime}")
    public void theCustomerHasCharged(String customerEmail, BigDecimal chargedEnergy, String chargePointId,
                                      LocalDateTime startTime, LocalDateTime endTime) {
        theCustomerHasStartedAChargingSession(customerEmail, chargePointId, startTime);
        theChargingSessionHasEnded(endTime, chargedEnergy);
    }

    // ---------- When ----------

    @When("the Customer {string} reads the Charging Session Costs")
    public void theCustomerReadsTheChargingSessionCosts(String customerEmail) {
        try {
            String chargingSessionId = chargingSession.getChargingSessionId();
            chargingSessionCosts = chargingSessionManager.readChargingSessionCosts(customerEmail, chargingSessionId);
            readChargingSession = chargingSessionManager.readChargingSession(customerEmail, chargingSessionId);
        } catch (IllegalArgumentException error) {
            readError = error;
        }
    }
    @When("the Customer {string} starts a Charging Session at the Charge Point {string} at {dateTime}")
    public void theCustomerStartsAChargingSession(String customerEmail, String chargePointId, LocalDateTime startTime) {
        try {
            chargingSession = chargingSessionManager.startChargingSession(customerEmail, chargePointId, startTime);
        } catch (IllegalArgumentException error) {
            startError = error;
        }
    }

    @When("the Customer ends the Charging Session at {dateTime} with {bigdecimal} kWh Charged Energy")
    public void theCustomerEndsTheChargingSession(LocalDateTime endTime, BigDecimal chargedEnergy) {
        try {
            chargingSessionManager.endChargingSession(chargingSession.getChargingSessionId(), endTime, chargedEnergy);
        } catch (IllegalArgumentException error) {
            endError = error;
        }
    }


    // ---------- Then ----------

    @Then("the Charging Session Costs are {bigdecimal} EUR")
    public void theChargingSessionCostsAre(BigDecimal expectedCosts) {
        assertThat(chargingSessionCosts).isEqualByComparingTo(expectedCosts);
    }

    @Then("the Customer sees the following Charging Session Costs:")
    public void theCustomerSeesTheFollowingChargingSessionCosts(Map<String, String> expectedCosts) {
        assertThat(readChargingSession.getChargingMode().name()).isEqualTo(expectedCosts.get("charging mode"));
        assertThat(BigDecimal.valueOf(readChargingSession.getChargingTime()))
                .isEqualByComparingTo(expectedCosts.get("charging time (minutes)"));

        // isEqualByComparingTo: 0.10 and 0.1 count as the same amount
        assertThat(readChargingSession.getChargedEnergy()).isEqualByComparingTo(expectedCosts.get("charged energy (kWh)"));
        assertThat(readChargingSession.getEnergyPrice()).isEqualByComparingTo(expectedCosts.get("energy price (EUR per kWh)"));
        assertThat(readChargingSession.getParkingPrice()).isEqualByComparingTo(expectedCosts.get("parking price (EUR per minute)"));
        assertThat(readChargingSession.calculateEnergyCosts()).isEqualByComparingTo(expectedCosts.get("energy costs (EUR)"));
        assertThat(readChargingSession.calculateParkingCosts()).isEqualByComparingTo(expectedCosts.get("parking costs (EUR)"));
        assertThat(readChargingSession.calculateChargingSessionCosts())
                .isEqualByComparingTo(expectedCosts.get("charging session costs (EUR)"));
    }

    @Then("the Charging Session Costs are not shown because {string}")
    public void theChargingSessionCostsAreNotShownBecause(String reason) {
        assertThat(readError).isNotNull();
        assertThat(readError).hasMessage(reason);
    }
    @Then("the Charging Session is running")
    public void theChargingSessionIsRunning() {
        assertThat(startError).isNull();
        assertThat(chargingSession).isNotNull();
        assertThat(chargingSession.isEnded()).isFalse();
    }

    @Then("the Charging Session has ended")
    public void theChargingSessionHasEnded() {
        assertThat(endError).isNull();
        assertThat(chargingSession.isEnded()).isTrue();
    }

    @Then("the Charging Session is not started because {string}")
    public void theChargingSessionIsNotStartedBecause(String reason) {
        assertThat(startError).isNotNull();
        assertThat(startError).hasMessage(reason);
    }

    @Then("the Charging Session is not ended because {string}")
    public void theChargingSessionIsNotEndedBecause(String reason) {
        assertThat(endError).isNotNull();
        assertThat(endError).hasMessage(reason);
    }
}
