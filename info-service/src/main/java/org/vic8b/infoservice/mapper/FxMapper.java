package org.vic8b.infoservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.vic8b.infoservice.dto.client.fx.FxRateResponseDto;
import org.vic8b.infoservice.dto.local.FxDto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface FxMapper {
    @Mapping(target = "localCurrency", source = "localCurrency")
    @Mapping(target = "rates", source = "rates")
    @Mapping(target = "source", constant = "Frankfurter")
    FxDto toFxDto(String localCurrency, Map<String, BigDecimal> rates);

    default Map<String, BigDecimal> toRates(List<FxRateResponseDto> response) {
        return response.stream()
                .collect(Collectors.toMap(FxRateResponseDto::quote, FxRateResponseDto::rate));
    }
}
