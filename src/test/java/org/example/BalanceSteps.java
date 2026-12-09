package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

public class BalanceSteps {
    /**
     * Step definitions for E12 - Review Transaction History (Customer), US33 - read Balance.
     */

    private final CustomerAccountManager customerAccountManager = CustomerAccountManager.getInstance();
    private BigDecimal shownBalance;
    private IllegalArgumentException balanceError;

    @When("the Customer {string} reads the Balance")
    public void theCustomerReadsTheBalance(String email){
        try {
            shownBalance = customerAccountManager.readBalance(email);
        }catch (IllegalArgumentException error){
            balanceError = error;
        }
    }

    @Then("the Customer sees the Balance {bigdecimal} EUR")
    public void theCustomerSeesTheBalance(BigDecimal expectedBalance) {
        assertThat(shownBalance).isEqualByComparingTo(expectedBalance);
    }

    @Then("the Balance cannot be read because {string}")
    public void theBalanceCannotBeReadBecause(String reason) {
        assertThat(balanceError).isNotNull();
        assertThat(balanceError).hasMessage(reason);
    }



}
