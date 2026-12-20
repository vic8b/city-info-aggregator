package org.vic8b.weatherservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.vic8b.weatherservice.client.WeatherForecastClient;
import org.vic8b.weatherservice.dto.local.ServiceResponseDto;
import org.vic8b.weatherservice.dto.local.WeatherDto;
import org.vic8b.weatherservice.dto.client.WeatherResponseDto;
import org.vic8b.weatherservice.exception.local.InvalidUnitsException;
import org.vic8b.weatherservice.mapper.WeatherForecastMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class WeatherService {
    private static final String CURRENT_PARAMS = "temperature_2m,apparent_temperature,weather_code";
    private static final String HOURLY_PARAMS = "temperature_2m";
    private static final int FORECAST_HOURS = 6;
    private static final String TIMEZONE = "GMT";
    private static final String SOURCE = "Open-Meteo Weather";

    private final WeatherForecastClient weatherForecastClient;
    private final WeatherForecastMapper weatherForecastMapper;

    public ServiceResponseDto<WeatherDto> getWeatherInfo(Double lat, Double lon, String units) {
        String temperatureUnit = getTemperatureUnit(units);
        log.info("Finding weather info for latitude: {}, longitude: {}, units: {}", lat, lon, units);
        WeatherResponseDto response = weatherForecastClient.search(lat, lon, temperatureUnit,
                CURRENT_PARAMS, HOURLY_PARAMS, FORECAST_HOURS, TIMEZONE);
        log.info("Found weather info for latitude: {}, longitude: {}, units: {}", lat, lon, units);
        WeatherDto weatherDto = weatherForecastMapper.toWeatherDto(response);
        return new ServiceResponseDto<>(weatherDto, SOURCE);
    }

    private static String getTemperatureUnit(String units) {
        return switch (units) {
            case "metric" -> "celsius";
            case "imperial" -> "fahrenheit";
            default -> throw new InvalidUnitsException("Unsupported units: " + units);
        };
    }
}
