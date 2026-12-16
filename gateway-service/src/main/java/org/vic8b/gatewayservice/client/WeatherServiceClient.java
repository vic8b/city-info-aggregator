package org.vic8b.gatewayservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.vic8b.gatewayservice.dto.ServiceResponseDto;
import org.vic8b.gatewayservice.dto.weather.WeatherDto;

@FeignClient(name = "WeatherServiceClient")
public interface WeatherServiceClient {
    @GetMapping("/internal/weather")
    ServiceResponseDto<WeatherDto> getWeather (@RequestParam Double lat, @RequestParam Double lon,
                                               @RequestParam String units);
}