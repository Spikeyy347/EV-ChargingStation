package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for E01 - Manage Charging Stations.
 */
public class ChargingStationSteps {

    private final ChargingStationManager chargingStationManager = ChargingStationManager.getInstance();
    private IllegalArgumentException creationError;

    // ---------- Given ----------

    @Given("the Charging Network has no Charging Stations")
    public void theChargingNetworkHasNoChargingStations() {
        assertThat(chargingStationManager.getChargingStations()).isEmpty();
    }

    @Given("the Owner has created the Charging Station {string} with address {string}")
    public void theOwnerHasCreatedTheChargingStation(String name, String address) {
        chargingStationManager.createChargingStation(name, address);
    }

    // ---------- When ----------

    @When("the Owner creates the Charging Station {string} with address {string}")
    public void theOwnerCreatesTheChargingStation(String name, String address) {
        try {
            chargingStationManager.createChargingStation(name, address);
        } catch (IllegalArgumentException error) {
            creationError = error;
        }
    }

    @When("the Owner creates the following Charging Stations:")
    public void theOwnerCreatesTheFollowingChargingStations(DataTable chargingStations) {
        for (Map<String, String> chargingStation : chargingStations.asMaps()) {
            chargingStationManager.createChargingStation(chargingStation.get("name"), chargingStation.get("address"));
        }
    }

    // ---------- Then ----------

    @Then("the Charging Network contains {int} Charging Station(s)")
    public void theChargingNetworkContainsChargingStations(int expectedNumberOfChargingStations) {
        assertThat(chargingStationManager.getChargingStations()).hasSize(expectedNumberOfChargingStations);
    }

    @Then("the Charging Network contains the Charging Station {string} with address {string}")
    public void theChargingNetworkContainsTheChargingStation(String name, String address) {
        assertThat(chargingStationManager.getChargingStation(name))
                .hasValueSatisfying(chargingStation -> assertThat(chargingStation.getAddress()).isEqualTo(address));
    }

    @Then("the Charging Station is not created because {string}")
    public void theChargingStationIsNotCreatedBecause(String reason) {
        assertThat(creationError).isNotNull();
        assertThat(creationError).hasMessage(reason);
    }
}
