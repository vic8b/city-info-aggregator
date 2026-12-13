package org.vic8b.gatewayservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.vic8b.gatewayservice.client.CityServiceClient;
import org.vic8b.gatewayservice.client.InfoServiceClient;
import org.vic8b.gatewayservice.client.WeatherServiceClient;
import org.vic8b.gatewayservice.dto.AggregatedCityDto;
import org.vic8b.gatewayservice.dto.MetaDto;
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
        Instant requestedAt = Instant.now();
        CityDto cityData = cityServiceClient.getCity(city);
        WeatherDto weatherData = weatherServiceClient.getWeather(cityData.lat(), cityData.lon(), units);
        List<AttractionDto> attractionInfo = infoServiceClient.getAttractions(cityData.lat(), cityData.lon(), lang,
                ATTRACTIONS_LIMIT);
        FxDto fxData = infoServiceClient.getFx(cityData.country());
        //TODO SOURCES
        MetaDto meta = new MetaDto(requestedAt, List.of());
        return new AggregatedCityDto(cityData, weatherData, attractionInfo, fxData, meta);
    }
}
