package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for E04 - Read Network Status (Owner) and E10 - Read Network Status (Customer).
 * The four Prices are always in this order:
 * Energy Price AC, Energy Price DC, Parking Price AC, Parking Price DC.
 */
public class NetworkStatusListSteps {

    private final ChargingStationManager chargingStationManager = ChargingStationManager.getInstance();
    private NetworkStatusList networkStatusList;

    // ---------- When ----------

    @When("the Owner/Customer reads the Network Status List")
    public void readsTheNetworkStatusList() {
        networkStatusList = chargingStationManager.readNetworkStatusList();
    }

    // ---------- Then ----------

    @Then("the Network Status List shows {int} Charging Station(s)")
    public void theNetworkStatusListShowsChargingStations(int expectedNumberOfChargingStations) {
        assertThat(networkStatusList.getChargingStations()).hasSize(expectedNumberOfChargingStations);
    }

    @Then("the Network Status List shows the Prices {bigdecimal}, {bigdecimal}, {bigdecimal}, {bigdecimal} for the Charging Station {string}")
    public void theNetworkStatusListShowsThePrices(BigDecimal energyPriceAC, BigDecimal energyPriceDC,
                                                   BigDecimal parkingPriceAC, BigDecimal parkingPriceDC,
                                                   String chargingStationName) {
        ChargingStation chargingStation = networkStatusList.getChargingStation(chargingStationName);

        // isEqualByComparingTo: 0.10 and 0.1 count as the same Price
        assertThat(chargingStation.getEnergyPriceAC()).isEqualByComparingTo(energyPriceAC);
        assertThat(chargingStation.getEnergyPriceDC()).isEqualByComparingTo(energyPriceDC);
        assertThat(chargingStation.getParkingPriceAC()).isEqualByComparingTo(parkingPriceAC);
        assertThat(chargingStation.getParkingPriceDC()).isEqualByComparingTo(parkingPriceDC);
    }

    @Then("the Network Status List shows the following Charge Points for the Charging Station {string}:")
    public void theNetworkStatusListShowsTheFollowingChargePoints(String chargingStationName, DataTable expectedChargePoints) {
        List<Map<String, String>> shownChargePoints = networkStatusList.getChargingStation(chargingStationName)
                .getChargePoints().stream()
                .map(chargePoint -> Map.of(
                        "charge point", chargePoint.getChargePointId(),
                        "charging mode", chargePoint.getChargingMode().name(),
                        "operating status", chargePoint.getOperatingStatus().toString()))
                .toList();
        assertThat(shownChargePoints).containsExactlyElementsOf(expectedChargePoints.asMaps());
    }

    @Then("the Network Status List shows no Charge Points for the Charging Station {string}")
    public void theNetworkStatusListShowsNoChargePoints(String chargingStationName) {
        assertThat(networkStatusList.getChargingStation(chargingStationName).getChargePoints()).isEmpty();
    }

    @Then("the Network Status List shows the following available Charge Points for the Charging Station {string}:")
    public void theNetworkStatusListShowsTheFollowingAvailableChargePoints(String chargingStationName,
                                                                         DataTable expectedChargePoints) {
        List<Map<String, String>> shownChargePoints = networkStatusList.getAvailableChargePoints(chargingStationName)
                .stream()
                .map(chargePoint -> Map.of(
                        "charge point", chargePoint.getChargePointId(),
                        "charging mode", chargePoint.getChargingMode().name()))
                .toList();
        assertThat(shownChargePoints).containsExactlyElementsOf(expectedChargePoints.asMaps());
    }

    @Then("the Network Status List shows no available Charge Points for the Charging Station {string}")
    public void theNetworkStatusListShowsNoAvailableChargePoints(String chargingStationName) {
        assertThat(networkStatusList.getAvailableChargePoints(chargingStationName)).isEmpty();
    }
}
