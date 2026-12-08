package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for E05 - Manage Operating Status.
 */

public class OperatingStatusSteps {

    private final ChargingStationManager chargingStationManager = ChargingStationManager.getInstance();
    private IllegalArgumentException statusError;

    @Given("the Owner has set the Operating Status of the Charge Point {string} to {string}")
    public void theOwnerHasSetTheOperatingStatus(String chargePointId, String operatingStatus) {
        chargingStationManager.setOperatingSatus(chargePointId, OperatingStatus.fromText(operatingStatus));
    }

    @When("the Owner sets the Operating Status of the Charge Point {string} to {string}")
    public void theOwnerSetsTheOperatingStatus(String chargePointId, String operatingStatus) {
        try {
            chargingStationManager.setOperatingSatus(chargePointId, OperatingStatus.fromText(operatingStatus));
        } catch (IllegalArgumentException error) {
            statusError = error;
        }
    }

    @Then("the Charge Point {string} has the Operating Status {string}")
    public void theChargePointHasTheOperatingStatus(String chargePointId, String operatingStatus) {
        ChargePoint chargePoint = chargingStationManager.readChargePoint(chargePointId).get();
        assertThat(chargePoint.getOperatingStatus()).isEqualTo(OperatingStatus.fromText(operatingStatus));
    }

    @Then("the Operating Status is not changed because {string}")
    public void theOperatingStatusIsNotChangedBecause(String reason) {
        assertThat(statusError).isNotNull();
        assertThat(statusError).hasMessage(reason);
    }

}
