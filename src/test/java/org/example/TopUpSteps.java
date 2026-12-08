package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

public class TopUpSteps {

    /**
     * Step definitions for E09 - Top up Customer Account.
     */

    private final CustomerAccountManager customerAccountManager = CustomerAccountManager.getInstance();
    private IllegalArgumentException topUpError;

    @Given("the Customer {string} has topped up {bigdecimal} EUR")
    public void theCustomerHasToppedUp(String email, BigDecimal amount){
        try{
            customerAccountManager.topUp(email, amount);
        } catch (IllegalArgumentException error) {
            topUpError = error;
        }
    }

    @When("the Customer {string} tops up {bigdecimal} EUR")
    public void theCustomerTopsUp(String email, BigDecimal amount) {
        try {
            customerAccountManager.topUp(email, amount);
        } catch (IllegalArgumentException error) {
            topUpError = error;
        }
    }

    @Then("the Top-up is rejected because {string}")
    public void theTopUpIsRejectedBecause(String reason){
        assertThat(topUpError).isNotNull();
        assertThat(topUpError).hasMessage(reason);
    }


}
