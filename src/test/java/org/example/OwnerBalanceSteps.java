package org.example;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

public class OwnerBalanceSteps {

    /**
     * Step definitions for E07 - Review Transaction History (Owner), US18 - read Balance of a Customer.
     */

    private final CustomerAccountManager customerAccountManager = CustomerAccountManager.getInstance();
    private BigDecimal shownBalance;
    private IllegalArgumentException balanceError;

    @When("the Owner reads the Balance of the Customer {string}")
    public void theOwnerReadsTheBalanceOfTheCustomer(String email) {
        try {
            CustomerAccount customerAccount = customerAccountManager.readRegisteredCustomerAccount(email);
            shownBalance = customerAccount.getBalance();
        }catch (IllegalArgumentException error) {
            balanceError = error;
        }
    }

    @Then("the Owner sees the Balance {bigdecimal} EUR")
    public void theOwnerSeesTheBalance(BigDecimal expectedBalance) {
        assertThat(shownBalance).isEqualByComparingTo(expectedBalance);
    }

    @Then("the Owner cannot read the Balance because {string}")
    public void theOwnerCannotReadTheBalanceBecause(String reason) {
        assertThat(balanceError).isNotNull();
        assertThat(balanceError).hasMessage(reason);
    }

}
