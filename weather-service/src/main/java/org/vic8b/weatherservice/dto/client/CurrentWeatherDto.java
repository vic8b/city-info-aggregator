package org.vic8b.weatherservice.dto.client;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CurrentWeatherDto(@JsonProperty("temperature_2m") Double temperature,
                         @JsonProperty("apparent_temperature") Double apparentTemperature,
                         @JsonProperty("weather_code") Integer weatherCode) {
}
