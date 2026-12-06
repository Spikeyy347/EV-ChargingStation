package org.example;

import io.cucumber.java.ParameterType;

/**
 * Custom Cucumber parameter types, so that glossary terms can be written directly in steps,
 * e.g. "with Charging Mode AC" instead of "with Charging Mode {string}".
 */
public class ParameterTypes {

    @ParameterType("AC|DC")
    public ChargingMode chargingMode(String chargingMode) {
        return ChargingMode.valueOf(chargingMode);
    }
}
