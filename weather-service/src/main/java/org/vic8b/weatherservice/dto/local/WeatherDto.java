package org.vic8b.weatherservice.dto.local;

import java.util.List;

public record WeatherDto(Double temp, Double feelsLike, String condition, List<ForecastHourDto> forecastHours) {
}
