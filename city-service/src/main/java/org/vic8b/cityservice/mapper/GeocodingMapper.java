package org.vic8b.cityservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.vic8b.cityservice.dto.CityDto;
import org.vic8b.cityservice.dto.GeocodingResultDto;

@Mapper(componentModel = "spring")
public interface GeocodingMapper {
    @Mapping(target = "country", source = "countryCode")
    @Mapping(target = "lon", source = "longitude")
    @Mapping(target = "lat", source = "latitude")
    CityDto toCityDto(GeocodingResultDto geocodingResultDto);
}
