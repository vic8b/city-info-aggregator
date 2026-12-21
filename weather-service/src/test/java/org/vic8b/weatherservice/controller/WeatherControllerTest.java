package org.vic8b.weatherservice.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.vic8b.weatherservice.dto.local.ForecastHourDto;
import org.vic8b.weatherservice.dto.local.ServiceResponseDto;
import org.vic8b.weatherservice.dto.local.WeatherDto;
import org.vic8b.weatherservice.exception.local.InvalidUnitsException;
import org.vic8b.weatherservice.service.WeatherService;

import java.time.Instant;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
class WeatherControllerTest {
    @Autowired
    MockMvc mvc;
    @MockitoBean
    WeatherService weatherService;

    @Test
    void getWeatherInfo_WithExistingInfo_AnsweredWithWeatherData() throws Exception {
        // given
        String lat = "53.24";
        String lon = "23.43";
        String units = "metric";
        ServiceResponseDto<WeatherDto> response = new ServiceResponseDto<>(
                new WeatherDto(20.3, 21.9, "Clear sky",
                        List.of(new ForecastHourDto(Instant.parse("2025-09-23T12:00:00Z"), 21.3))), "Open-Meteo Weather");
        when(weatherService.getWeatherInfo(53.24, 23.43, units)).thenReturn(response);

        // when + then
        mvc.perform(get("/internal/weather")
                        .param("lat", lat)
                        .param("lon", lon)
                        .param("units", units))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.temp").value(20.3))
                .andExpect(jsonPath("$.data.feelsLike").value(21.9))
                .andExpect(jsonPath("$.data.condition").value("Clear sky"))
                .andExpect(jsonPath("$.data.forecastHours.length()").value(1))
                .andExpect(jsonPath("$.data.forecastHours[0].t").value("2025-09-23T12:00:00Z"))
                .andExpect(jsonPath("$.data.forecastHours[0].temp").value(21.3))
                .andExpect(jsonPath("$.source").value("Open-Meteo Weather"));
    }

    @Test
    void getWeatherInfo_WithInvalidUnits_AnsweredWithBadRequestStatus() throws Exception {
        // given
        String lat = "53.24";
        String lon = "23.43";
        when(weatherService.getWeatherInfo(53.24, 23.43, "invalid"))
                .thenThrow(new InvalidUnitsException("Unsupported units: invalid"));

        // when + then
        mvc.perform(get("/internal/weather")
                        .param("lat", lat)
                        .param("lon", lon)
                        .param("units", "invalid"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Unsupported units: invalid"))
                .andExpect(jsonPath("$.httpCode").value(400))
                .andExpect(jsonPath("$.timestamp").exists());
    }
}
