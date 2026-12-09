package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for reading the Transaction History: US17 (E07, Owner) and US32 (E12, Customer).
 */
public class TransactionHistorySteps {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final CustomerAccountManager customerAccountManager = CustomerAccountManager.getInstance();
    private String readEmail;
    private List<Transaction> readTransactionHistory;
    private IllegalArgumentException readError;

    // ---------- Given ----------

    @Given("the Customer {string} has topped up {bigdecimal} EUR at {dateTime}")
    public void theCustomerHasToppedUpAt(String email, BigDecimal amount, LocalDateTime date) {
        try {
            customerAccountManager.topUp(email, amount, date);
        } catch (IllegalArgumentException error) {
            // a rejected Top-up must not appear in the Transaction History
        }
    }

    // ---------- When ----------

    @When("the Customer {string} reads the Transaction History")
    public void theCustomerReadsTheTransactionHistory(String email) {
        readTransactionHistory(email);
    }

    @When("the Owner reads the Transaction History of the Customer {string}")
    public void theOwnerReadsTheTransactionHistoryOfTheCustomer(String email) {
        readTransactionHistory(email);
    }

    private void readTransactionHistory(String email) {
        readEmail = email;
        readTransactionHistory = null;
        readError = null;
        try {
            readTransactionHistory = customerAccountManager.readTransactionHistory(email);
        } catch (IllegalArgumentException error) {
            readError = error;
        }
    }

    // ---------- Then ----------

    @Then("the Transaction History is empty")
    public void theTransactionHistoryIsEmpty() {
        assertThat(readTransactionHistory).isNotNull().isEmpty();
    }

    @Then("the Customer/Owner sees the following Transactions:")
    public void seesTheFollowingTransactions(List<Map<String, String>> expectedTransactions) {
        assertThat(readTransactionHistory).hasSize(expectedTransactions.size());
        for (int index = 0; index < expectedTransactions.size(); index++) {
            Map<String, String> expected = expectedTransactions.get(index);
            Transaction transaction = readTransactionHistory.get(index);
            assertThat(transaction.getDate().format(DATE_FORMAT)).isEqualTo(expected.get("date"));
            assertThat(transaction.getTransactionType().toString()).isEqualTo(expected.get("transaction type"));
            assertThat(transaction.getAmount()).isEqualByComparingTo(new BigDecimal(expected.get("amount")));
        }
    }

    @Then("the Owner sees {int} Transaction(s)")
    public void theOwnerSeesTransactions(int expectedNumberOfTransactions) {
        assertThat(readTransactionHistory).hasSize(expectedNumberOfTransactions);
    }

    @Then("the Charging Session in the Transaction History shows:")
    public void theChargingSessionInTheTransactionHistoryShows(Map<String, String> expected) {
        Transaction transaction = readTransactionHistory.stream()
                .filter(Transaction::isChargingSession)
                .findFirst()
                .orElseThrow();
        ChargingSession chargingSession = transaction.getChargingSession();
        assertThat(chargingSession.getChargingStation().getName()).isEqualTo(expected.get("charging station"));
        assertThat(chargingSession.getChargePoint().getChargePointId()).isEqualTo(expected.get("charge point"));
        assertThat(chargingSession.getChargingMode()).hasToString(expected.get("charging mode"));
        assertThat(chargingSession.getChargingTime()).isEqualTo(Long.parseLong(expected.get("charging time (minutes)")));
        assertThat(chargingSession.getChargedEnergy())
                .isEqualByComparingTo(new BigDecimal(expected.get("charged energy (kWh)")));
        assertThat(transaction.getAmount().negate()).isEqualByComparingTo(new BigDecimal(expected.get("costs (EUR)")));
    }

    @Then("the Transaction History shows a Balance of {bigdecimal} EUR")
    public void theTransactionHistoryShowsABalanceOf(BigDecimal expectedBalance) {
        assertThat(readTransactionHistory).isNotNull();
        assertThat(customerAccountManager.readRegisteredCustomerAccount(readEmail).getBalance())
                .isEqualByComparingTo(expectedBalance);
    }

    @Then("the Transaction History is not shown because {string}")
    public void theTransactionHistoryIsNotShownBecause(String reason) {
        assertThat(readError).isNotNull();
        assertThat(readError).hasMessage(reason);
    }
}
