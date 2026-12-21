package org.vic8b.weatherservice.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.vic8b.weatherservice.exception.local.InvalidUnitsException;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum UnitSystem {
    METRIC("metric", "celsius"),
    IMPERIAL("imperial", "fahrenheit");

    private final String value;
    private final String temperatureUnit;

    public static UnitSystem fromValue(String value) {
        return Arrays.stream(values())
                .filter(unit -> unit.getValue().equals(value))
                .findFirst()
                .orElseThrow(() -> new InvalidUnitsException("Unsupported units: " + value));

    }
}
