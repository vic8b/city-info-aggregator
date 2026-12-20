package org.vic8b.weatherservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.vic8b.weatherservice.dto.ErrorMessageDto;
import org.vic8b.weatherservice.dto.local.ServiceResponseDto;
import org.vic8b.weatherservice.dto.local.WeatherDto;
import org.vic8b.weatherservice.service.WeatherService;

@Tag(name = "Weather", description = "City weather data endpoint")
@RestController
@RequiredArgsConstructor
@RequestMapping("/internal/weather")
public class WeatherController {
    private final WeatherService weatherService;

    @Operation(summary = "Get weather data for city")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully gathered weather information"),
            @ApiResponse(responseCode = "400", description = "Unsupported measurements units",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected internal error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "502", description = "Weather Forecast API communication failed",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "503", description = "Weather Forecast API temporarily unavailable",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
    })
    @GetMapping
    public ServiceResponseDto<WeatherDto> getWeatherInfo(@RequestParam Double lat, @RequestParam Double lon, @RequestParam String units) {
        return weatherService.getWeatherInfo(lat, lon, units);
    }
}
