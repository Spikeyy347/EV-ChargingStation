package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for E02 - Manage Charge Points.
 */
public class ChargePointSteps {

    private final ChargingStationManager chargingStationManager = ChargingStationManager.getInstance();
    private IllegalArgumentException creationError;

    // ---------- Given ----------

    @Given("the Owner has created the Charge Point {string} with Charging Mode {chargingMode} at the Charging Station {string}")
    public void theOwnerHasCreatedTheChargePoint(String chargePointId, ChargingMode chargingMode, String chargingStationName) {
        chargingStationManager.createChargePoint(chargingStationName, chargePointId, chargingMode);
    }

    @Given("the Owner has created the following Charge Points at the Charging Station {string}:")
    public void theOwnerHasCreatedTheFollowingChargePoints(String chargingStationName, DataTable chargePoints) {
        theOwnerCreatesTheFollowingChargePoints(chargingStationName, chargePoints);
    }

    // ---------- When ----------

    @When("the Owner creates the Charge Point {string} with Charging Mode {chargingMode} at the Charging Station {string}")
    public void theOwnerCreatesTheChargePoint(String chargePointId, ChargingMode chargingMode, String chargingStationName) {
        try {
            chargingStationManager.createChargePoint(chargingStationName, chargePointId, chargingMode);
        } catch (IllegalArgumentException error) {
            creationError = error;
        }
    }

    @When("the Owner creates the following Charge Points at the Charging Station {string}:")
    public void theOwnerCreatesTheFollowingChargePoints(String chargingStationName, DataTable chargePoints) {
        for (Map<String, String> chargePoint : chargePoints.asMaps()) {
            chargingStationManager.createChargePoint(
                    chargingStationName,
                    chargePoint.get("charge point"),
                    ChargingMode.valueOf(chargePoint.get("charging mode")));
        }
    }

    // ---------- Then ----------

    @Then("the Charging Station {string} has {int} Charge Point(s)")
    public void theChargingStationHasChargePoints(String chargingStationName, int expectedNumberOfChargePoints) {
        assertThat(readChargingStation(chargingStationName).getChargePoints()).hasSize(expectedNumberOfChargePoints);
    }

    @Then("the Charging Station {string} has the Charge Point {string} with Charging Mode {chargingMode}")
    public void theChargingStationHasTheChargePoint(String chargingStationName, String chargePointId, ChargingMode chargingMode) {
        assertThat(readChargingStation(chargingStationName).getChargePoints())
                .anySatisfy(chargePoint -> {
                    assertThat(chargePoint.getChargePointId()).isEqualTo(chargePointId);
                    assertThat(chargePoint.getChargingMode()).isEqualTo(chargingMode);
                });
    }

    @Then("the Charge Point {string} is available")
    public void theChargePointIsAvailable(String chargePointId) {
        assertThat(chargingStationManager.readChargePoint(chargePointId))
                .hasValueSatisfying(chargePoint -> assertThat(chargePoint.isAvailable()).isTrue());
    }

    @Then("the Charge Point is not created because {string}")
    public void theChargePointIsNotCreatedBecause(String reason) {
        assertThat(creationError).isNotNull();
        assertThat(creationError).hasMessage(reason);
    }

    private ChargingStation readChargingStation(String chargingStationName) {
        return chargingStationManager.readChargingStation(chargingStationName).orElseThrow();
    }
}
