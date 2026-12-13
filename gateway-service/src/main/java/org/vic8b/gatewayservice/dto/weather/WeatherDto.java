package org.vic8b.gatewayservice.dto.weather;

import java.util.List;

public record WeatherDto(Double temp, Double feelsLike, String condition, List<ForecastHourDto> forecastHours) {
}
