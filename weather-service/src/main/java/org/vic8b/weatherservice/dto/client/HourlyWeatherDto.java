package org.vic8b.weatherservice.dto.client;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.List;

public record HourlyWeatherDto(List<LocalDateTime> time, @JsonProperty("temperature_2m") List<Double> temperature) {
}
