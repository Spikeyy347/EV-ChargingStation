package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for E03 - Manage Customer Accounts.
 */
public class CustomerAccountSteps {

    private final CustomerAccountManager customerAccountManager = CustomerAccountManager.getInstance();
    private IllegalArgumentException registrationError;

    // ---------- Given ----------

    @Given("the Charging Network has no Customer Accounts")
    public void theChargingNetworkHasNoCustomerAccounts() {
        assertThat(customerAccountManager.readCustomerAccounts()).isEmpty();
    }

    @Given("the person {string} has registered with email {string} and Password {string}")
    public void thePersonHasRegistered(String name, String email, String password) {
        customerAccountManager.registerCustomerAccount(name, email, password);
    }

    // ---------- When ----------

    @When("the person {string} registers with email {string} and Password {string}")
    public void thePersonRegisters(String name, String email, String password) {
        try {
            customerAccountManager.registerCustomerAccount(name, email, password);
        } catch (IllegalArgumentException error) {
            registrationError = error;
        }
    }

    @When("the following persons register:")
    public void theFollowingPersonsRegister(DataTable persons) {
        for (Map<String, String> person : persons.asMaps()) {
            customerAccountManager.registerCustomerAccount(
                    person.get("name"), person.get("email"), person.get("password"));
        }
    }

    // ---------- Then ----------

    @Then("the Charging Network contains {int} Customer Account(s)")
    public void theChargingNetworkContainsCustomerAccounts(int expectedNumberOfCustomerAccounts) {
        assertThat(customerAccountManager.readCustomerAccounts()).hasSize(expectedNumberOfCustomerAccounts);
    }

    @Then("{string} is a Customer and is allowed to charge")
    public void isACustomerAndIsAllowedToCharge(String email) {
        assertThat(customerAccountManager.isCustomer(email)).isTrue();
    }

    @Then("{string} is not a Customer and is not allowed to charge")
    public void isNotACustomerAndIsNotAllowedToCharge(String email) {
        assertThat(customerAccountManager.isCustomer(email)).isFalse();
    }

    @Then("the Customer Account {string} belongs to {string}")
    public void theCustomerAccountBelongsTo(String email, String name) {
        assertThat(customerAccountManager.readCustomerAccount(email))
                .hasValueSatisfying(customerAccount -> assertThat(customerAccount.getName()).isEqualTo(name));
    }

    @Then("the Balance of the Customer Account {string} is {bigdecimal} EUR")
    public void theBalanceOfTheCustomerAccountIs(String email, BigDecimal expectedBalance) {
        assertThat(customerAccountManager.readCustomerAccount(email))
                .hasValueSatisfying(customerAccount ->
                        assertThat(customerAccount.getBalance()).isEqualByComparingTo(expectedBalance));
    }

    @Then("the Customer Account is not registered because {string}")
    public void theCustomerAccountIsNotRegisteredBecause(String reason) {
        assertThat(registrationError).isNotNull();
        assertThat(registrationError).hasMessage(reason);
    }
}
