package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for E02 - Manage Charge Points.
 */
public class ChargePointSteps {

    private final ChargingStationManager chargingStationManager = ChargingStationManager.getInstance();
    private IllegalArgumentException creationError;
    private List<ChargePoint> chargePointOverview;
    private IllegalArgumentException readError;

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

    @When("the Owner reads the Charge Points of the Charging Station {string}")
    public void theOwnerReadsTheChargePointsOfTheChargingStation(String chargingStationName) {
        try {
            chargePointOverview = chargingStationManager.readChargePoints(chargingStationName);
        } catch (IllegalArgumentException error) {
            readError = error;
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

    @Then("the Owner sees the following Charge Points:")
    public void theOwnerSeesTheFollowingChargePoints(DataTable expectedChargePoints) {
        List<Map<String, String>> shownChargePoints = chargePointOverview.stream()
                .map(chargePoint -> Map.of(
                        "charge point", chargePoint.getChargePointId(),
                        "charging mode", chargePoint.getChargingMode().name()))
                .toList();
        assertThat(shownChargePoints).containsExactlyElementsOf(expectedChargePoints.asMaps());
    }

    @Then("the Owner sees {int} Charge Point(s)")
    public void theOwnerSeesChargePoints(int expectedNumberOfChargePoints) {
        assertThat(chargePointOverview).hasSize(expectedNumberOfChargePoints);
    }

    @Then("the Charging Station {string} offers {int} Charge Point(s) with Charging Mode {chargingMode}")
    public void theChargingStationOffersChargePointsWithChargingMode(String chargingStationName,
                                                                     int expectedNumberOfChargePoints,
                                                                     ChargingMode chargingMode) {
        assertThat(readChargingStation(chargingStationName).countChargePoints(chargingMode))
                .isEqualTo(expectedNumberOfChargePoints);
    }

    @Then("the Owner sees no Charge Points")
    public void theOwnerSeesNoChargePoints() {
        assertThat(chargePointOverview).isEmpty();
    }

    @Then("the Charge Points are not shown because {string}")
    public void theChargePointsAreNotShownBecause(String reason) {
        assertThat(readError).isNotNull();
        assertThat(readError).hasMessage(reason);
    }

    private ChargingStation readChargingStation(String chargingStationName) {
        return chargingStationManager.readChargingStation(chargingStationName).orElseThrow();
    }
}
