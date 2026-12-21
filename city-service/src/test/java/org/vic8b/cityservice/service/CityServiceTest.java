package org.vic8b.cityservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.vic8b.cityservice.client.GeocodingClient;
import org.vic8b.cityservice.dto.CityDto;
import org.vic8b.cityservice.dto.GeocodingResponseDto;
import org.vic8b.cityservice.dto.GeocodingResultDto;
import org.vic8b.cityservice.dto.ServiceResponseDto;
import org.vic8b.cityservice.exception.client.CityNotFoundException;
import org.vic8b.cityservice.mapper.GeocodingMapper;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CityServiceTest {
    GeocodingClient geocodingClient;
    GeocodingMapper geocodingMapper;
    CityService cityService;

    @BeforeEach
    void setup() {
        geocodingClient = Mockito.mock(GeocodingClient.class);
        geocodingMapper = Mappers.getMapper(GeocodingMapper.class);
        cityService = new CityService(geocodingClient, geocodingMapper);
    }

    @Test
    void getCityInfo_WithExistingInfo_ReturnedServiceResponseDto() {
        // given
        GeocodingResponseDto geocodingResponseDto = new GeocodingResponseDto(
                List.of(new GeocodingResultDto("Test", "PL", 21.00, 34.00)));
        when(geocodingClient.search("Test", 1)).thenReturn(geocodingResponseDto);

        // when
        ServiceResponseDto<CityDto> result = cityService.getCityInfo("Test");

        // then
        assertAll(
                () -> assertThat(result.data().name()).isEqualTo("Test"),
                () -> assertThat(result.data().country()).isEqualTo("PL"),
                () -> assertThat(result.data().lat()).isEqualTo(21.00),
                () -> assertThat(result.data().lon()).isEqualTo(34.00),
                () -> assertThat(result.source()).isEqualTo("Open-Meteo Geocoding")
        );
    }

    @Test
    void getCityInfo_WithNotExistingInfo_ThrownCityNotFoundException() {
        // given
        when(geocodingClient.search("Test", 1)).thenReturn(new GeocodingResponseDto(List.of()));

        // when + then
        assertThatThrownBy(() -> cityService.getCityInfo("Test")).isInstanceOf(CityNotFoundException.class);
    }
}
