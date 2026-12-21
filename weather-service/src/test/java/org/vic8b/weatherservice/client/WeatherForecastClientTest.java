package org.vic8b.weatherservice.client;

import com.github.tomakehurst.wiremock.WireMockServer;
import feign.RetryableException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.vic8b.weatherservice.dto.client.WeatherResponseDto;
import org.vic8b.weatherservice.exception.client.WeatherForecastErrorException;
import org.wiremock.spring.ConfigureWireMock;
import org.wiremock.spring.EnableWireMock;
import org.wiremock.spring.InjectWireMock;

import java.time.LocalDateTime;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;

@SpringBootTest
@EnableWireMock(@ConfigureWireMock(name = "weatherforecast", filesUnderClasspath = "wiremock/weatherforecast",
        baseUrlProperties = "weatherforecast.api.url"))
class WeatherForecastClientTest {
    @InjectWireMock("weatherforecast")
    WireMockServer wireMock;

    @Autowired
    WeatherForecastClient weatherForecastClient;

    @BeforeEach
    void reset() {
        wireMock.resetAll();
    }

    @Test
    void search_WithExistingWeatherForecastData_ReturnsData() {
        // given + when
        WeatherResponseDto response = weatherForecastClient.search(53.24, 23.43, "celsius",
                "temperature_2m,apparent_temperature,weather_code", "temperature_2m",
                6, "GMT");

        // then
        assertAll(
                () -> assertThat(response.current().temperature()).isEqualTo(20.3),
                () -> assertThat(response.current().apparentTemperature()).isEqualTo(21.9),
                () -> assertThat(response.current().weatherCode()).isEqualTo(0),
                () -> assertThat(response.hourly().time()).containsExactly(
                        LocalDateTime.parse("2025-09-23T12:00"),
                        LocalDateTime.parse("2025-09-23T13:00"),
                        LocalDateTime.parse("2025-09-23T14:00"),
                        LocalDateTime.parse("2025-09-23T15:00"),
                        LocalDateTime.parse("2025-09-23T16:00"),
                        LocalDateTime.parse("2025-09-23T17:00")
                ),
                () -> assertThat(response.hourly().temperature()).containsExactly(21.3, 22.1, 22.5, 21.8, 20.6,
                        19.4)
        );
    }

    @Test
    void search_WithBadRequest_ThrownWeatherForecastErrorException() {
        // given
        wireMock.stubFor(get(urlPathEqualTo("/v1/forecast"))
                .willReturn(badRequest()));

        // when + then
        assertThatThrownBy(
                () -> weatherForecastClient.search(53.24, 23.43, "celsius",
                        "temperature_2m,apparent_temperature,weather_code", "temperature_2m",
                        6, "GMT")).isInstanceOf(WeatherForecastErrorException.class);
    }

    @Test
    void search_WithServiceUnavailable_ThrowsRetryableException() {
        // given
        wireMock.stubFor(get(urlPathEqualTo("/v1/forecast"))
                .willReturn(aResponse().withStatus(503)));

        // when + then
        assertThatThrownBy(() -> weatherForecastClient.search(53.24, 23.43, "celsius",
                "temperature_2m,apparent_temperature,weather_code", "temperature_2m",
                6, "GMT")).isInstanceOf(RetryableException.class);
        wireMock.verify(2, getRequestedFor(urlPathEqualTo("/v1/forecast")));
    }
}
