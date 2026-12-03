package org.example;

import io.cucumber.java.Before;

/**
 * Resets the in-memory state before every scenario, so that each feature file
 * runs standalone and in any order (see CODING_GUIDELINES.md).
 */
public class Hooks {

    @Before
    public void resetChargingNetwork() {
        ChargingStationManager.getInstance().reset();
    }
}
