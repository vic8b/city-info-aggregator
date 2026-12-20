package org.vic8b.weatherservice.dto.local;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

public record ForecastHourDto(@JsonProperty("t") Instant timestamp, Double temp) {
}
