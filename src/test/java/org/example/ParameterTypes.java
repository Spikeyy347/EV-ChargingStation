package org.example;

import io.cucumber.java.ParameterType;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Custom Cucumber parameter types, so that glossary terms can be written directly in steps,
 * e.g. "with Charging Mode AC" instead of "with Charging Mode {string}".
 */
public class ParameterTypes {

    @ParameterType("AC|DC")
    public ChargingMode chargingMode(String chargingMode) {
        return ChargingMode.valueOf(chargingMode);
    }

    /** A date and time like 2026-12-09 10:00 */
    @ParameterType("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}")
    public LocalDateTime dateTime(String dateTime) {
        return LocalDateTime.parse(dateTime, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }
}
