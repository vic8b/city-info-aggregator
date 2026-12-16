package org.vic8b.weatherservice.dto.client;

public record WeatherResponseDto(CurrentWeatherDto current, HourlyWeatherDto hourly) {
}
