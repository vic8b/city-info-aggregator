package org.vic8b.weatherservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.vic8b.weatherservice.client.WeatherForecastClient;
import org.vic8b.weatherservice.dto.client.WeatherResponseDto;
import org.vic8b.weatherservice.dto.local.ServiceResponseDto;
import org.vic8b.weatherservice.dto.local.WeatherDto;
import org.vic8b.weatherservice.mapper.WeatherForecastMapper;
import org.vic8b.weatherservice.model.UnitSystem;

import static org.vic8b.weatherservice.constant.WeatherConstants.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class WeatherService {
    private final WeatherForecastClient weatherForecastClient;
    private final WeatherForecastMapper weatherForecastMapper;

    public ServiceResponseDto<WeatherDto> getWeatherInfo(Double lat, Double lon, String units) {
        String temperatureUnit = UnitSystem.fromValue(units).getTemperatureUnit();
        log.info("Finding weather info for latitude: {}, longitude: {}, units: {}", lat, lon, units);
        WeatherResponseDto response = weatherForecastClient.search(lat, lon, temperatureUnit,
                CURRENT_PARAMS, HOURLY_PARAMS, FORECAST_HOURS, TIMEZONE);
        log.info("Found weather info for latitude: {}, longitude: {}, units: {}", lat, lon, units);
        WeatherDto weatherDto = weatherForecastMapper.toWeatherDto(response);
        return new ServiceResponseDto<>(weatherDto, SOURCE);
    }
}
