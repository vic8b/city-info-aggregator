package org.vic8b.cityservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.vic8b.cityservice.client.GeocodingClient;
import org.vic8b.cityservice.dto.CityDto;
import org.vic8b.cityservice.dto.GeocodingResponseDto;
import org.vic8b.cityservice.dto.GeocodingResultDto;
import org.vic8b.cityservice.dto.ServiceResponseDto;
import org.vic8b.cityservice.exception.client.CityNotFoundException;
import org.vic8b.cityservice.mapper.GeocodingMapper;

import static org.vic8b.cityservice.constant.GeocodingConstants.SEARCH_RESULT_LIMIT;
import static org.vic8b.cityservice.constant.GeocodingConstants.SOURCE;

@Service
@RequiredArgsConstructor
@Slf4j
public class CityService {
    private final GeocodingClient geocodingClient;
    private final GeocodingMapper geocodingMapper;

    public ServiceResponseDto<CityDto> getCityInfo(String query) {
        log.info("Finding city for query: {}", query);
        GeocodingResponseDto response = geocodingClient.search(query, SEARCH_RESULT_LIMIT);
        if (response.results() == null || response.results().isEmpty()) {
            throw new CityNotFoundException(query);
        }
        GeocodingResultDto result = response.results().getFirst();
        log.info("Found city {} ({}) for query {}", result.name(), result.countryCode(), query);
        CityDto cityDto = geocodingMapper.toCityDto(result);
        return new ServiceResponseDto<>(cityDto, SOURCE);
    }
}
