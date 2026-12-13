package org.vic8b.gatewayservice.dto.weather;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

public record ForecastHourDto(@JsonProperty("t") Instant timestamp, Double temp) {
}
