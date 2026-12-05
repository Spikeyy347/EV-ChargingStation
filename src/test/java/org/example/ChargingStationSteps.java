package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for E01 - Manage Charging Stations.
 */
public class ChargingStationSteps {

    private final ChargingStationManager chargingStationManager = ChargingStationManager.getInstance();
    private IllegalArgumentException creationError;
    private List<ChargingStation> chargingStationOverview;

    // ---------- Given ----------

    @Given("the Charging Network has no Charging Stations")
    public void theChargingNetworkHasNoChargingStations() {
        assertThat(chargingStationManager.readChargingStations()).isEmpty();
    }

    @Given("the Owner has created the following Charging Stations:")
    public void theOwnerHasCreatedTheFollowingChargingStations(DataTable chargingStations) {
        theOwnerCreatesTheFollowingChargingStations(chargingStations);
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

    @When("the Owner reads all Charging Stations")
    public void theOwnerReadsAllChargingStations() {
        chargingStationOverview = chargingStationManager.readChargingStations();
    }

    // ---------- Then ----------

    @Then("the Charging Network contains {int} Charging Station(s)")
    public void theChargingNetworkContainsChargingStations(int expectedNumberOfChargingStations) {
        assertThat(chargingStationManager.readChargingStations()).hasSize(expectedNumberOfChargingStations);
    }

    @Then("the Charging Network contains the Charging Station {string} with address {string}")
    public void theChargingNetworkContainsTheChargingStation(String name, String address) {
        assertThat(chargingStationManager.readChargingStation(name))
                .hasValueSatisfying(chargingStation -> assertThat(chargingStation.getAddress()).isEqualTo(address));
    }

    @Then("the Charging Station is not created because {string}")
    public void theChargingStationIsNotCreatedBecause(String reason) {
        assertThat(creationError).isNotNull();
        assertThat(creationError).hasMessage(reason);
    }

    @Then("the Owner sees the following Charging Stations:")
    public void theOwnerSeesTheFollowingChargingStations(DataTable expectedChargingStations) {
        List<Map<String, String>> shownChargingStations = chargingStationOverview.stream()
                .map(chargingStation -> Map.of(
                        "name", chargingStation.getName(),
                        "address", chargingStation.getAddress()))
                .toList();
        assertThat(shownChargingStations).containsExactlyElementsOf(expectedChargingStations.asMaps());
    }

    @Then("the Owner sees no Charging Stations")
    public void theOwnerSeesNoChargingStations() {
        assertThat(chargingStationOverview).isEmpty();
    }

    @Then("the Owner sees {int} Charging Station(s)")
    public void theOwnerSeesChargingStations(int expectedNumberOfChargingStations) {
        assertThat(chargingStationOverview).hasSize(expectedNumberOfChargingStations);
    }

    @Then("the Owner sees the Charging Station {string} with address {string}")
    public void theOwnerSeesTheChargingStation(String name, String address) {
        assertThat(chargingStationOverview)
                .anySatisfy(chargingStation -> {
                    assertThat(chargingStation.getName()).isEqualTo(name);
                    assertThat(chargingStation.getAddress()).isEqualTo(address);
                });
    }
}
