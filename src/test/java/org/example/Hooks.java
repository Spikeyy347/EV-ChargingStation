package org.example;

import io.cucumber.java.Before;
public class Hooks {

    @Before
    public void resetChargingNetwork() {
        ChargingStationManager.getInstance().reset();
        CustomerAccountManager.getInstance().reset();
        ChargingSessionManager.getInstance().reset();
    }
}
