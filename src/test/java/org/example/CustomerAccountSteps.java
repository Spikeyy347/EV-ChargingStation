package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for E03 - Manage Customer Accounts.
 */
public class CustomerAccountSteps {

    private final CustomerAccountManager customerAccountManager = CustomerAccountManager.getInstance();
    private IllegalArgumentException registrationError;
    private CustomerAccount readCustomerAccount;
    private IllegalArgumentException readError;
    private List<CustomerAccount> customerAccountOverview;

    // ---------- Given ----------

    @Given("the Charging Network has no Customer Accounts")
    public void theChargingNetworkHasNoCustomerAccounts() {
        assertThat(customerAccountManager.readCustomerAccounts()).isEmpty();
    }

    @Given("the person {string} has registered with email {string} and Password {string}")
    public void thePersonHasRegistered(String name, String email, String password) {
        customerAccountManager.registerCustomerAccount(name, email, password);
    }

    @Given("the following persons have registered:")
    public void theFollowingPersonsHaveRegistered(DataTable persons) {
        theFollowingPersonsRegister(persons);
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

    @When("the Customer/person {string} reads the Customer Account")
    public void theCustomerReadsTheCustomerAccount(String email) {
        try {
            readCustomerAccount = customerAccountManager.readRegisteredCustomerAccount(email);
        } catch (IllegalArgumentException error) {
            readError = error;
        }
    }
    @When("the Owner reads all Customer Accounts")
    public void theOwnerReadsAllCustomerAccounts() {
        customerAccountOverview = customerAccountManager.readCustomerAccounts();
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

    @Then("the Customer sees the following registration data:")
    public void theCustomerSeesTheFollowingRegistrationData(Map<String, String> registrationData) {
        assertThat(readCustomerAccount).isNotNull();
        assertThat(readCustomerAccount.getName()).isEqualTo(registrationData.get("name"));
        assertThat(readCustomerAccount.getEmail()).isEqualTo(registrationData.get("email"));
    }

    @Then("the Customer sees a Balance of {bigdecimal} EUR")
    public void theCustomerSeesABalanceOf(BigDecimal expectedBalance) {
        assertThat(readCustomerAccount).isNotNull();
        assertThat(readCustomerAccount.getBalance()).isEqualByComparingTo(expectedBalance);
    }

    @Then("the Customer sees the Password as {string}")
    public void theCustomerSeesThePasswordAs(String maskedPassword) {
        assertThat(readCustomerAccount).isNotNull();
        assertThat(readCustomerAccount.getMaskedPassword()).isEqualTo(maskedPassword);
    }

    @Then("the Customer Account does not show the Password {string}")
    public void theCustomerAccountDoesNotShowThePassword(String password) {
        assertThat(readCustomerAccount).isNotNull();
        assertThat(readCustomerAccount.getMaskedPassword()).isNotEqualTo(password);
        assertThat(readCustomerAccount.toString()).doesNotContain(password);
    }

    @Then("the Customer Account cannot be read because {string}")
    public void theCustomerAccountCannotBeReadBecause(String reason) {
        assertThat(readError).isNotNull();
        assertThat(readError).hasMessage(reason);
    }
    @Then("the Owner sees the following Customer Accounts:")
    public void theOwnerSeesTheFollowingCustomerAccounts(DataTable expectedCustomerAccounts) {
        List<Map<String, String>> expectedRows = expectedCustomerAccounts.asMaps();
        assertThat(customerAccountOverview).hasSize(expectedRows.size());

        for (int index = 0; index < expectedRows.size(); index++) {
            Map<String, String> expected = expectedRows.get(index);
            CustomerAccount customerAccount = customerAccountOverview.get(index);

            assertThat(customerAccount.getName()).isEqualTo(expected.get("name"));
            assertThat(customerAccount.getEmail()).isEqualTo(expected.get("email"));
            assertThat(customerAccount.getBalance()).isEqualByComparingTo(new BigDecimal(expected.get("balance")));
        }
    }

    @Then("the Owner sees {int} Customer Account(s)")
    public void theOwnerSeesCustomerAccounts(int expectedNumberOfCustomerAccounts) {
        assertThat(customerAccountOverview).hasSize(expectedNumberOfCustomerAccounts);
    }

    @Then("the overview of Customer Accounts contains {string}")
    public void theOverviewOfCustomerAccountsContains(String email) {
        assertThat(customerAccountOverview)
                .extracting(CustomerAccount::getEmail)
                .contains(email);
    }
    @Then("the overview of Customer Accounts does not show the Password {string}")
    public void theOverviewOfCustomerAccountsDoesNotShowThePassword(String password) {
        for (CustomerAccount customerAccount : customerAccountOverview) {
            assertThat(customerAccount.toString()).doesNotContain(password);
            assertThat(customerAccount.getMaskedPassword()).isNotEqualTo(password);
        }
    }
}
