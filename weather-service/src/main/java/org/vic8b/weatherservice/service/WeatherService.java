package org.vic8b.weatherservice.service;

import org.springframework.stereotype.Service;
import org.vic8b.weatherservice.dto.ForecastHourDto;
import org.vic8b.weatherservice.dto.WeatherDto;

import java.time.Instant;
import java.util.List;

@Service
public class WeatherService {
    // TODO: Replace stub data with external API integration.
    public WeatherDto getWeatherInfo(Double lat, Double lon, String units) {
        return new WeatherDto(18.4, 17.9, "Cloudy",
                List.of(new ForecastHourDto(Instant.parse("2026-12-13T12:00:00Z"), 19.2)));
    }
}
