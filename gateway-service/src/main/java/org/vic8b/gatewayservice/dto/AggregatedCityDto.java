package org.vic8b.gatewayservice.dto;

import org.vic8b.gatewayservice.dto.city.CityDto;
import org.vic8b.gatewayservice.dto.info.AttractionDto;
import org.vic8b.gatewayservice.dto.info.FxDto;
import org.vic8b.gatewayservice.dto.weather.WeatherDto;

import java.util.List;

public record AggregatedCityDto(CityDto city, WeatherDto weather, List<AttractionDto> info, FxDto fx, MetaDto meta) {
}
