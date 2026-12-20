package org.vic8b.cityservice.client;

import com.github.tomakehurst.wiremock.WireMockServer;
import feign.RetryableException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.vic8b.cityservice.dto.GeocodingResponseDto;
import org.vic8b.cityservice.exception.GeocodingClientException;
import org.wiremock.spring.ConfigureWireMock;
import org.wiremock.spring.EnableWireMock;
import org.wiremock.spring.InjectWireMock;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;

@SpringBootTest
@EnableWireMock(@ConfigureWireMock(name = "geocoding", filesUnderClasspath = "wiremock/geocoding",
        baseUrlProperties = "geocoding.api.url"))
class GeocodingClientTest {
    @InjectWireMock("geocoding")
    WireMockServer wireMock;

    @Autowired
    GeocodingClient geocodingClient;

    @BeforeEach
    void reset() {
        wireMock.resetAll();
    }

    @Test
    void search_WithExistingCityData_ReturnsData() {
        // given + when
        GeocodingResponseDto response = geocodingClient.search("Test", 1);

        // then
        assertAll(
                () -> assertThat(response.results().getFirst().name()).isEqualTo("Test"),
                () -> assertThat(response.results().getFirst().countryCode()).isEqualTo("PL"),
                () -> assertThat(response.results().getFirst().latitude()).isEqualTo(20.0),
                () -> assertThat(response.results().getFirst().longitude()).isEqualTo(20.0)
        );
    }

    @Test
    void search_WithNotExistingCityData_ThrownGeocodingClientException() {
        // given
        wireMock.stubFor(get(urlPathEqualTo("/v1/search"))
                .willReturn(notFound()));

        // when + then
        assertThatThrownBy(() -> geocodingClient.search("Test", 1))
                .isInstanceOf(GeocodingClientException.class);
    }

    @Test
    void search_WithServiceUnavailable_ThrowsRetryableException() {
        // given
        wireMock.stubFor(get(urlPathEqualTo("/v1/search"))
                .withQueryParam("name", equalTo("Test"))
                .withQueryParam("count", equalTo("1"))
                .willReturn(aResponse().withStatus(503)));

        // when + then
        assertThatThrownBy(() -> geocodingClient.search("Test", 1))
                .isInstanceOf(RetryableException.class);

        wireMock.verify(2, getRequestedFor(urlPathEqualTo("/v1/search"))
                .withQueryParam("name", equalTo("Test"))
                .withQueryParam("count", equalTo("1")));
    }
}
