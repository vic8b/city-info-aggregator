package org.vic8b.weatherservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.vic8b.weatherservice.config.FeignWeatherForecastClientConfig;
import org.vic8b.weatherservice.dto.client.WeatherResponseDto;

@FeignClient(name = "WeatherForecastClient", configuration = FeignWeatherForecastClientConfig.class)
public interface WeatherForecastClient {
    @GetMapping
    WeatherResponseDto search(@RequestParam Double latitude, @RequestParam Double longitude,
                              @RequestParam("temperature_unit") String temperatureUnit,
                              @RequestParam String current, @RequestParam String hourly,
                              @RequestParam("forecast_hours") int forecastHours,
                              @RequestParam String timezone);
}
