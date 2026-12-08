package org.example;

import java.math.BigDecimal;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.assertj.core.api.Assertions.assertThat;

public class PriceStep {

/**
 * Step definitions for E03 - Manage Prices.
 * The four Prices are always in this order:
 * Energy Price AC, Energy Price DC, Parking Price AC, Parking Price DC.
 */

private final ChargingStationManager chargingStationManager = ChargingStationManager.getInstance();
private IllegalArgumentException priceError;

    @Given("the Owner has set the Prices of the Charging Station {string} to {bigdecimal}, {bigdecimal}, {bigdecimal}, {bigdecimal}")
    public void theOwnerHasSetThePrices(String chargingStationName, BigDecimal energyPriceAC, BigDecimal energyPriceDC,
                                        BigDecimal parkingPriceAC, BigDecimal parkingPriceDC) {
        chargingStationManager.setPrices(chargingStationName, energyPriceAC, energyPriceDC, parkingPriceAC, parkingPriceDC);
    }

    @When("the Owner sets the Prices of the Charging Station {string} to {bigdecimal}, {bigdecimal}, {bigdecimal}, {bigdecimal}")
    public void theOwnerSetsThePrices(String chargingStationName, BigDecimal energyPriceAC, BigDecimal energyPriceDC,
                                      BigDecimal parkingPriceAC, BigDecimal parkingPriceDC) {
        try {
            chargingStationManager.setPrices(chargingStationName, energyPriceAC, energyPriceDC, parkingPriceAC, parkingPriceDC);
        } catch (IllegalArgumentException error) {
            priceError = error;
        }
    }

    @Then("the Charging Station {string} has the Prices {bigdecimal}, {bigdecimal}, {bigdecimal}, {bigdecimal}")
    public void theChargingStationHasThePrices(String chargingStationName, BigDecimal energyPriceAC, BigDecimal energyPriceDC,
                                               BigDecimal parkingPriceAC, BigDecimal parkingPriceDC) {
        ChargingStation chargingStation = chargingStationManager.readChargingStation(chargingStationName).orElseThrow();

        // isEqualByComparingTo: 0.10 and 0.1 count as the same Price
        assertThat(chargingStation.getEnergyPriceAC()).isEqualByComparingTo(energyPriceAC);
        assertThat(chargingStation.getEnergyPriceDC()).isEqualByComparingTo(energyPriceDC);
        assertThat(chargingStation.getParkingPriceAC()).isEqualByComparingTo(parkingPriceAC);
        assertThat(chargingStation.getParkingPriceDC()).isEqualByComparingTo(parkingPriceDC);
    }

    @Then("the Prices are not set because {string}")
    public void thePricesAreNotSetBecause(String reason) {
        assertThat(priceError).isNotNull();
        assertThat(priceError).hasMessage(reason);
    }
}
