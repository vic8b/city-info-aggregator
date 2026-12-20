package org.vic8b.gatewayservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.vic8b.gatewayservice.client.CityServiceClient;
import org.vic8b.gatewayservice.client.InfoServiceClient;
import org.vic8b.gatewayservice.client.WeatherServiceClient;
import org.vic8b.gatewayservice.dto.AggregatedCityDto;
import org.vic8b.gatewayservice.dto.MetaDto;
import org.vic8b.gatewayservice.dto.ServiceResponseDto;
import org.vic8b.gatewayservice.dto.city.CityDto;
import org.vic8b.gatewayservice.dto.info.AttractionDto;
import org.vic8b.gatewayservice.dto.info.FxDto;
import org.vic8b.gatewayservice.dto.weather.WeatherDto;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CityAggregationService {
    private static final long ATTRACTIONS_LIMIT = 3L;

    private final CityServiceClient cityServiceClient;
    private final WeatherServiceClient weatherServiceClient;
    private final InfoServiceClient infoServiceClient;

    public AggregatedCityDto getCityInfo(String city, String lang, String units) {
        log.info("Getting city info for city: {}, language: {}, units: {}", city, lang, units);
        Instant requestedAt = Instant.now();
        log.debug("Fetching city data");
        ServiceResponseDto<CityDto> cityResponse = cityServiceClient.getCity(city);
        CityDto cityData = cityResponse.data();
        log.debug("Fetching weather data");
        ServiceResponseDto<WeatherDto> weatherResponse = weatherServiceClient.getWeather(cityData.lat(), cityData.lon(), units);
        log.debug("Fetching attraction data");
        ServiceResponseDto<List<AttractionDto>> infoResponse = infoServiceClient.getAttractions(cityData.lat(),
                cityData.lon(), lang, ATTRACTIONS_LIMIT);
        log.debug("Fetching exchange rates");
        FxDto fxData = infoServiceClient.getFx(cityData.country());
        List<String> sources = List.of(cityResponse.source(), weatherResponse.source(), infoResponse.source(),
                fxData.source());
        MetaDto meta = new MetaDto(requestedAt, sources);
        log.info("Successfully aggregated data for city: {}, sources: {}", city, sources);
        return new AggregatedCityDto(cityData, weatherResponse.data(), infoResponse.data(), fxData, meta);
    }
}
