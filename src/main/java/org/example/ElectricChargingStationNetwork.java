package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Main class: demonstrates the business objects without any test code (step definitions).
 */
public class ElectricChargingStationNetwork {

    private ElectricChargingStationNetwork() {}

    public static void main(String[] args) {
        System.out.println("Welcome to the Electric Charging Station Network");

        ChargingStationManager chargingStationManager = ChargingStationManager.getInstance();

        // US01 - create Charging Station
        System.out.println();
        System.out.println("=== US01: Owner creates Charging Stations ===");
        chargingStationManager.createChargingStation("Vienna Central", "Mariahilfer Straße 1, 1060 Vienna");
        chargingStationManager.createChargingStation("Graz Hauptplatz", "Hauptplatz 1, 8010 Graz");
        chargingStationManager.createChargingStation("Linz Donau", "Untere Donaulände 7, 4020 Linz");
        System.out.println(chargingStationManager);

        System.out.println();
        System.out.println("Owner tries to create a Charging Station with an existing name:");
        try {
            chargingStationManager.createChargingStation("Vienna Central", "Praterstern 1, 1020 Vienna");
        } catch (IllegalArgumentException error) {
            System.out.println("  -> rejected: " + error.getMessage());
        }

        // US02 - read Charging Stations
        System.out.println();
        System.out.println("=== US02: Owner reads all Charging Stations ===");
        for (ChargingStation chargingStation : chargingStationManager.readChargingStations()) {
            System.out.println("  - " + chargingStation.getName() + ", " + chargingStation.getAddress());
        }

        // US05 - create Charge Point (AC or DC)
        System.out.println();
        System.out.println("=== US05: Owner creates Charge Points ===");
        chargingStationManager.createChargePoint("Vienna Central", "VIE-1", ChargingMode.AC);
        chargingStationManager.createChargePoint("Vienna Central", "VIE-2", ChargingMode.AC);
        chargingStationManager.createChargePoint("Vienna Central", "VIE-3", ChargingMode.DC);
        chargingStationManager.createChargePoint("Graz Hauptplatz", "GRZ-1", ChargingMode.DC);
        chargingStationManager.createChargePoint("Graz Hauptplatz", "GRZ-2", ChargingMode.DC);
        for (ChargingStation chargingStation : chargingStationManager.readChargingStations()) {
            System.out.println(chargingStation);
            for (ChargePoint chargePoint : chargingStation.getChargePoints()) {
                System.out.println("    - " + chargePoint);
            }
        }

        System.out.println();
        System.out.println("Owner tries to create a Charge Point at a Charging Station that does not exist:");
        try {
            chargingStationManager.createChargePoint("Salzburg Mitte", "SBG-1", ChargingMode.AC);
        } catch (IllegalArgumentException error) {
            System.out.println("  -> rejected: " + error.getMessage());
        }

        // US06 - read Charge Points of a Charging Station
        System.out.println();
        System.out.println("=== US06: Owner reads the Charge Points of each Charging Station ===");
        for (ChargingStation chargingStation : chargingStationManager.readChargingStations()) {
            List<ChargePoint> chargePoints = chargingStationManager.readChargePoints(chargingStation.getName());
            System.out.println(chargingStation.getName() + ": " + chargePoints.size() + " Charge Point(s), "
                    + chargingStation.countChargePoints(ChargingMode.AC) + " x AC, "
                    + chargingStation.countChargePoints(ChargingMode.DC) + " x DC");
            for (ChargePoint chargePoint : chargePoints) {
                System.out.println("    - " + chargePoint.getChargePointId() + " (" + chargePoint.getChargingMode() + ")");
            }
        }

        //US13 - set Charge Point state (Operating Status)
        System.out.println();
        System.out.println("=== US13: Owner sets the Operating Status of Charge Points ===");
        chargingStationManager.setOperatingSatus("VIE-3", OperatingStatus.OUT_OF_ORDER);
        chargingStationManager.setOperatingSatus("GRZ-1", OperatingStatus.OCCUPIED);
        System.out.println(chargingStationManager.readChargePoint("VIE-3").get());
        System.out.println(chargingStationManager.readChargePoint("GRZ-1").get());

        System.out.println();
        System.out.println("Owner tries to set the Operating Status of a Charge Point that does not exist:");
        try {
            chargingStationManager.setOperatingSatus("XYZ-3", OperatingStatus.OCCUPIED);
        } catch (IllegalArgumentException error){
            System.out.println("rejected" + error.getMessage());
        }

        //US09 - set Prices of a Charging Station
        System.out.println();
        System.out.println("=== US09: Owner sets the Prices of the Charging Stations ===");
        chargingStationManager.setPrices("Vienna Central",
                new BigDecimal("0.40"), new BigDecimal("0.65"), new BigDecimal("0.05"), new BigDecimal("0.10"));
        chargingStationManager.setPrices("Graz Hauptplatz",
                new BigDecimal("0.40"), new BigDecimal("0.60"), new BigDecimal("0.04"), new BigDecimal("0.08"));

        for(ChargingStation chargingStation : chargingStationManager.readChargingStations()){
            System.out.println(chargingStation.getName() + ":");
            System.out.println(" Energy Price AC: " + chargingStation.getEnergyPriceAC() + " EUR price per kwh");
            System.out.println(" Energy Price DC: " + chargingStation.getEnergyPriceDC() + " EUR price per kwh");
            System.out.println(" Parking Price AC: " + chargingStation.getParkingPriceAC() + " EUR price per minute");
            System.out.println(" Parking Price DC: " + chargingStation.getParkingPriceDC() + " EUR price per minute");
        }

        System.out.println();
        System.out.println("Owner tries to set a negative price: ");
        try{
            chargingStationManager.setPrices("Linz Donau",
                    new BigDecimal("-0.10"),new BigDecimal("0.60"),new BigDecimal("0.04"),new BigDecimal("0.08"));
        } catch (IllegalArgumentException error){
            System.out.println(("Rejected: " + error.getMessage()));
        }


        // US11 - read Network Status List (Owner)
        System.out.println();
        System.out.println("=== US11: Owner reads the Network Status List ===");
        NetworkStatusList networkStatusList = chargingStationManager.readNetworkStatusList();
        System.out.println(networkStatusList);

        // US26 - read Network Status List (Customer)
        System.out.println();
        System.out.println("=== US26: Customer reads the Network Status List ===");
        for (ChargingStation chargingStation : chargingStationManager.readNetworkStatusList().getChargingStations()) {
            System.out.println(chargingStation.getName() + ": Energy AC " + chargingStation.getEnergyPriceAC()
                    + " EUR/kWh, Energy DC " + chargingStation.getEnergyPriceDC()
                    + " EUR/kWh, Parking AC " + chargingStation.getParkingPriceAC()
                    + " EUR/min, Parking DC " + chargingStation.getParkingPriceDC() + " EUR/min");
            List<ChargePoint> availableChargePoints = chargingStation.getAvailableChargePoints();
            if (availableChargePoints.isEmpty()) {
                System.out.println("    no available Charge Points");
            }
            for (ChargePoint chargePoint : availableChargePoints) {
                System.out.println("    - " + chargePoint.getChargePointId() + " (" + chargePoint.getChargingMode() + ") is available");
            }
        }


        // US20 - register as Customer
        CustomerAccountManager customerAccountManager = CustomerAccountManager.getInstance();
        System.out.println();
        System.out.println("=== US20: Customers register Customer Accounts ===");
        customerAccountManager.registerCustomerAccount("Anna Berger", "anna.berger@mail.at", "Secret123");
        customerAccountManager.registerCustomerAccount("Max Huber", "max.huber@mail.at", "Passw0rd!");
        System.out.println(customerAccountManager);
        System.out.println("Is anna.berger@mail.at allowed to charge? " + customerAccountManager.isCustomer("anna.berger@mail.at"));
        System.out.println("Is lisa.gruber@mail.at allowed to charge? " + customerAccountManager.isCustomer("lisa.gruber@mail.at"));

        System.out.println();
        System.out.println("A person tries to register with an email address that is already used:");
        try {
            customerAccountManager.registerCustomerAccount("Anna Müller", "anna.berger@mail.at", "Other456");
        } catch (IllegalArgumentException error) {
            System.out.println("  -> rejected: " + error.getMessage());
        }

        // US21 - read Customer Account
        System.out.println();
        System.out.println("=== US21: Customer reads the own Customer Account ===");
        CustomerAccount annasCustomerAccount = customerAccountManager.readRegisteredCustomerAccount("anna.berger@mail.at");
        System.out.println("  Name:     " + annasCustomerAccount.getName());
        System.out.println("  Email:    " + annasCustomerAccount.getEmail());
        System.out.println("  Password: " + annasCustomerAccount.getMaskedPassword());
        System.out.println("  Balance:  " + annasCustomerAccount.getBalance() + " EUR");

        System.out.println();
        System.out.println("A person without a Customer Account tries to read a Customer Account:");
        try {
            customerAccountManager.readRegisteredCustomerAccount("lisa.gruber@mail.at");
        } catch (IllegalArgumentException error) {
            System.out.println("  -> rejected: " + error.getMessage());
        }
        // US15 - read Customer Accounts
        System.out.println();
        System.out.println("=== US15: Owner reads all Customer Accounts ===");
        List<CustomerAccount> customerAccounts = customerAccountManager.readCustomerAccounts();
        System.out.println(customerAccounts.size() + " registered Customer(s):");
        for (CustomerAccount customerAccount : customerAccounts) {
            System.out.println("  - " + customerAccount.getName()
                    + " (" + customerAccount.getEmail() + "), Balance: "
                    + customerAccount.getBalance() + " EUR");
        }

        //US24 -  top up Balance ( prepaid)
        System.out.println();
        System.out.println("=== US24: Customer tops up the Balance ===");
        customerAccountManager.topUp("anna.berger@mail.at", new BigDecimal("20.00"), LocalDateTime.of(2026, 12, 8, 9, 0));
        customerAccountManager.topUp("anna.berger@mail.at", new BigDecimal("12.50"), LocalDateTime.of(2026, 12, 8, 18, 0));
        CustomerAccount anna = customerAccountManager.readRegisteredCustomerAccount("anna.berger@mail.at");
        System.out.println("balance of Anna Berger: " + anna.getBalance() + " EUR");

        System.out.println();
        System.out.println("Customer tries to top up 0 EUR");
        try {
            customerAccountManager.topUp("anna.berger@mail.at", new BigDecimal("0"));
        } catch ( IllegalArgumentException error){
            System.out.println(" rejected: " + error.getMessage());
        }

        // US30 - read Charging Session Costs
        ChargingSessionManager chargingSessionManager = ChargingSessionManager.getInstance();
        System.out.println();
        System.out.println("=== US30: Customer reads the Charging Session Costs ===");
        ChargingSession chargingSession = chargingSessionManager.startChargingSession(
                "anna.berger@mail.at", "VIE-1", LocalDateTime.of(2026, 12, 9, 10, 0));
        System.out.println("Owner changes the Prices of Vienna Central while Anna is charging ...");
        chargingStationManager.setPrices("Vienna Central",
                new BigDecimal("0.60"), new BigDecimal("0.80"), new BigDecimal("0.08"), new BigDecimal("0.15"));
        chargingSessionManager.endChargingSession(chargingSession.getChargingSessionId(),
                LocalDateTime.of(2026, 12, 9, 11, 0), new BigDecimal("20"));

        ChargingSession annasChargingSession = chargingSessionManager.readChargingSession(
                "anna.berger@mail.at", chargingSession.getChargingSessionId());
        System.out.println("  Charging Mode:  " + annasChargingSession.getChargingMode());
        System.out.println("  Charged Energy: " + annasChargingSession.getChargedEnergy() + " kWh");
        System.out.println("  Charging Time:  " + annasChargingSession.getChargingTime() + " minutes");
        System.out.println("  Energy Costs:   " + annasChargingSession.getChargedEnergy() + " kWh x "
                + annasChargingSession.getEnergyPrice() + " EUR/kWh = " + annasChargingSession.calculateEnergyCosts() + " EUR");
        System.out.println("  Parking Costs:  " + annasChargingSession.getChargingTime() + " min x "
                + annasChargingSession.getParkingPrice() + " EUR/min = " + annasChargingSession.calculateParkingCosts() + " EUR");
        System.out.println("  Charging Session Costs (Prices valid at the start): "
                + chargingSessionManager.readChargingSessionCosts("anna.berger@mail.at", chargingSession.getChargingSessionId())
                + " EUR");

        System.out.println();
        System.out.println("Max tries to read the Charging Session Costs of Anna's Charging Session:");
        try {
            chargingSessionManager.readChargingSessionCosts("max.huber@mail.at", chargingSession.getChargingSessionId());
        } catch (IllegalArgumentException error) {
            System.out.println("  -> rejected: " + error.getMessage());
        }

        //US18 - read Balance of a Customer (Owner)
        System.out.println();
        System.out.println("=== US18: Owner reads the Balance of a Customer ===");
        CustomerAccount annasAccount = customerAccountManager.readRegisteredCustomerAccount("anna.berger@mail.at");
        CustomerAccount maxsAccount = customerAccountManager.readRegisteredCustomerAccount("max.huber@mail.at");
        System.out.println("Balance of " +  annasAccount.getName() + ": " + annasAccount.getBalance() + " EUR");
        System.out.println("Balance of " +  maxsAccount.getName() + ": " + maxsAccount.getBalance() + " EUR");
        System.out.println();
        System.out.println("Owner tries to read the Balance of a person without a Customer Account:");
        try {
            customerAccountManager.readRegisteredCustomerAccount("lisa.gruber@mail.at");
        } catch (IllegalArgumentException error) {
            System.out.println("  -> rejected: " + error.getMessage());
        }


        // US29 - start and end a Charging Session
        System.out.println();
        System.out.println("=== US29: Customer starts and ends a Charging Session ===");
        CustomerAccount annasCustomerAccountForCharging = customerAccountManager.readRegisteredCustomerAccount("anna.berger@mail.at");
        System.out.println("Balance of Anna before charging: " + annasCustomerAccountForCharging.getBalance() + " EUR");
        ChargingSession annasNextChargingSession = chargingSessionManager.startChargingSession(
                "anna.berger@mail.at", "VIE-2", LocalDateTime.of(2026, 12, 9, 14, 0));
        System.out.println("  started: " + annasNextChargingSession);
        System.out.println("  " + chargingStationManager.readChargePoint("VIE-2").get());
        chargingSessionManager.endChargingSession(annasNextChargingSession.getChargingSessionId(),
                LocalDateTime.of(2026, 12, 9, 14, 30), new BigDecimal("15"));
        System.out.println("  ended:   " + annasNextChargingSession);
        System.out.println("  " + chargingStationManager.readChargePoint("VIE-2").get());
        System.out.println("Balance of Anna after charging: " + annasCustomerAccountForCharging.getBalance() + " EUR");

        System.out.println();
        System.out.println("Max tries to start a Charging Session without a positive Balance:");
        try {
            chargingSessionManager.startChargingSession("max.huber@mail.at", "VIE-1", LocalDateTime.of(2026, 12, 9, 15, 0));
        } catch (IllegalArgumentException error) {
            System.out.println("  -> rejected: " + error.getMessage());
        }

        System.out.println();
        System.out.println("Anna tries to start a Charging Session at a Charge Point that is out of order:");
        try {
            chargingSessionManager.startChargingSession("anna.berger@mail.at", "VIE-3", LocalDateTime.of(2026, 12, 9, 15, 0));
        } catch (IllegalArgumentException error) {
            System.out.println("  -> rejected: " + error.getMessage());
        }

        //US33 - read Balance
        System.out.println();
        System.out.println("=== US33: Customer reads the Balance ===");
        System.out.println("Balance of anna.berger@mail.at: " +customerAccountManager.readBalance("anna.berger@mail.at") + " EUR");
        System.out.println("Balance of max.huber@mail.at: " + customerAccountManager.readBalance("max.huber@mail.at") + " EUR");
        System.out.println();
        System.out.println("A person without a Customer Account tries to read a Balance:");
        try{
            customerAccountManager.readBalance("lisa.gruber@mail.at");
        } catch( IllegalArgumentException error) {
            System.out.println("  -> rejected: " + error.getMessage());
        }

        // US32 - read Transaction History (Customer)
        System.out.println();
        System.out.println("=== US32: Customer reads the own Transaction History ===");
        customerAccountManager.topUp("anna.berger@mail.at", new BigDecimal("15.00"), LocalDateTime.of(2026, 12, 9, 16, 0));
        for (Transaction transaction : customerAccountManager.readTransactionHistory("anna.berger@mail.at")) {
            System.out.println("  " + transaction);
        }
        System.out.println("  Balance: " + customerAccountManager.readBalance("anna.berger@mail.at") + " EUR");

        // US17 - read Transaction History of a Customer (Owner)
        System.out.println();
        System.out.println("=== US17: Owner reads the Transaction History of a Customer ===");
        customerAccountManager.topUp("max.huber@mail.at", new BigDecimal("40.00"), LocalDateTime.of(2026, 12, 7, 8, 30));
        System.out.println("Transaction History of max.huber@mail.at:");
        for (Transaction transaction : customerAccountManager.readTransactionHistory("max.huber@mail.at")) {
            System.out.println("  " + transaction);
        }

        System.out.println();
        System.out.println("Owner tries to read the Transaction History of an unknown Customer:");
        try {
            customerAccountManager.readTransactionHistory("lisa.gruber@mail.at");
        } catch (IllegalArgumentException error) {
            System.out.println("  -> rejected: " + error.getMessage());
        }
    }
}
