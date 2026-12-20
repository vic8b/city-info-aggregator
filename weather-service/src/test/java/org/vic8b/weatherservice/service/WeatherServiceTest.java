package org.vic8b.weatherservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.vic8b.weatherservice.client.WeatherForecastClient;
import org.vic8b.weatherservice.dto.client.CurrentWeatherDto;
import org.vic8b.weatherservice.dto.client.HourlyWeatherDto;
import org.vic8b.weatherservice.dto.client.WeatherResponseDto;
import org.vic8b.weatherservice.dto.local.ForecastHourDto;
import org.vic8b.weatherservice.dto.local.ServiceResponseDto;
import org.vic8b.weatherservice.dto.local.WeatherDto;
import org.vic8b.weatherservice.exception.local.InvalidUnitsException;
import org.vic8b.weatherservice.mapper.WeatherForecastMapper;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WeatherServiceTest {
    WeatherForecastClient weatherForecastClient;
    WeatherForecastMapper weatherForecastMapper;
    WeatherService weatherService;

    @BeforeEach
    void setup() {
        weatherForecastClient = Mockito.mock(WeatherForecastClient.class);
        weatherForecastMapper = Mappers.getMapper(WeatherForecastMapper.class);
        weatherService = new WeatherService(weatherForecastClient, weatherForecastMapper);
    }

    @Test
    void getWeatherInfo_WIthExistingInfo_ReturnedServiceResponseDto() {
        // given
        WeatherResponseDto weatherResponseDto = new WeatherResponseDto(
                new CurrentWeatherDto(20.3, 21.9, 0),
                new HourlyWeatherDto(List.of(LocalDateTime.parse("2025-09-23T12:00")),
                        List.of(21.3))
        );
        when(weatherForecastClient.search(53.24, 23.43, "celsius",
                "temperature_2m,apparent_temperature,weather_code", "temperature_2m",
                6, "GMT"))
                .thenReturn(weatherResponseDto);

        // when
        ServiceResponseDto<WeatherDto> response = weatherService.getWeatherInfo(53.24, 23.43, "metric");

        // then
        assertAll(
                () -> assertThat(response.data().temp()).isEqualTo(20.3),
                () -> assertThat(response.data().feelsLike()).isEqualTo(21.9),
                () -> assertThat(response.data().condition()).isEqualTo("Clear sky"),
                () -> assertThat(response.data().forecastHours())
                        .containsExactly(new ForecastHourDto(Instant.parse("2025-09-23T12:00:00Z"), 21.3)),
                () -> assertThat(response.source()).isEqualTo("Open-Meteo Weather")
        );
    }

    @Test
    void getWeatherInfo_WithInvalidUnits_ThrownInvalidUnitsException() {
        // when + then
        assertThatThrownBy(
                () -> weatherService.getWeatherInfo(53.24, 23.43, "invalid"))
                .isInstanceOf(InvalidUnitsException.class);
        verifyNoInteractions(weatherForecastClient);
    }
}
