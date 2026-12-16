package org.vic8b.weatherservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.vic8b.weatherservice.dto.local.ServiceResponseDto;
import org.vic8b.weatherservice.dto.local.WeatherDto;
import org.vic8b.weatherservice.service.WeatherService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/internal/weather")
public class WeatherController {
    private final WeatherService weatherService;

    @GetMapping
    public ServiceResponseDto<WeatherDto> getWeatherInfo(@RequestParam Double lat, @RequestParam Double lon, @RequestParam String units) {
        return weatherService.getWeatherInfo(lat, lon, units);
    }
}
