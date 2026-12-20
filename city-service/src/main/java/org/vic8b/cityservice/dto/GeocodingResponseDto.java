package org.vic8b.cityservice.dto;

import java.util.List;

public record GeocodingResponseDto(List<GeocodingResultDto> results) {
}
