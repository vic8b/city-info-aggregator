package org.vic8b.weatherservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.vic8b.weatherservice.dto.local.ForecastHourDto;
import org.vic8b.weatherservice.dto.client.HourlyWeatherDto;
import org.vic8b.weatherservice.dto.local.WeatherDto;
import org.vic8b.weatherservice.dto.client.WeatherResponseDto;
import org.vic8b.weatherservice.resolver.WeatherCodeResolver;

import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.IntStream;

@Mapper(componentModel = "spring")
public interface WeatherForecastMapper {
    @Mapping(target = "temp", source = "current.temperature")
    @Mapping(target = "feelsLike", source = "current.apparentTemperature")
    @Mapping(target = "condition", source = "current.weatherCode")
    @Mapping(target = "forecastHours", source = "hourly")
    WeatherDto toWeatherDto(WeatherResponseDto responseDto);

    default List<ForecastHourDto> toForecastHours(HourlyWeatherDto hourly) {
        return IntStream.range(0, hourly.time().size())
                .mapToObj(i -> new ForecastHourDto(hourly.time().get(i).toInstant(ZoneOffset.UTC),
                        hourly.temperature().get(i)))
                .toList();
    }

    default String mapWeatherCode(Integer weatherCode) {
        return WeatherCodeResolver.resolve(weatherCode);
    }
}
