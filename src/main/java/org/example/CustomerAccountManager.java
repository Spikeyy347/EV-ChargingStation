package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class CustomerAccountManager {

    private static final CustomerAccountManager INSTANCE = new CustomerAccountManager();

    private final List<CustomerAccount> customerAccounts = new ArrayList<>();

    private CustomerAccountManager() {}

    public static CustomerAccountManager getInstance() {
        return INSTANCE;
    }

    public CustomerAccount registerCustomerAccount(String name, String email, String password) {
        CustomerAccount customerAccount = new CustomerAccount(name, email, password);
        if (readCustomerAccount(email).isPresent()) {
            throw new IllegalArgumentException("A Customer Account with the email address '" + email + "' already exists");
        }
        customerAccounts.add(customerAccount);
        return customerAccount;
    }

    public List<CustomerAccount> readCustomerAccounts() {

        return List.copyOf(customerAccounts);
    }

    public Optional<CustomerAccount> readCustomerAccount(String email) {
        return customerAccounts.stream()
                .filter(customerAccount -> customerAccount.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    /**
     * US21: reads the Customer Account with the given email address (ignoring upper/lower case),
     * so that the Customer can verify the registration data.
     *
     * @throws IllegalArgumentException if no Customer Account with this email address exists
     */
    public CustomerAccount readRegisteredCustomerAccount(String email) {
        return readCustomerAccount(email)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No Customer Account with the email address '" + email + "' exists"));
    }

    /**
     * US24: the customer tops up the balance of the Customer Account (prepaid)
     */
    public void topUp(String email, BigDecimal amount){
        CustomerAccount customerAccount = readRegisteredCustomerAccount(email);
        customerAccount.topUp(amount);
    }

    /**
     * US33: the Customer reads the Balance of the own Customer Account.
     */

    public BigDecimal readBalance(String email){
        CustomerAccount customerAccount = readRegisteredCustomerAccount(email);
        return  customerAccount.getBalance();
    }

    public boolean isCustomer(String email) {
        return readCustomerAccount(email).isPresent();
    }

    public CustomerAccountManager reset() {
        customerAccounts.clear();
        return this;
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("Customers (" + customerAccounts.size() + " Customer Accounts)");
        for (CustomerAccount customerAccount : customerAccounts) {
            text.append(System.lineSeparator()).append("  - ").append(customerAccount);
        }
        return text.toString();
    }
}
