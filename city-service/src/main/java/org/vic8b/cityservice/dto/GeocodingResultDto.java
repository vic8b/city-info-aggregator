package org.vic8b.cityservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GeocodingResultDto(String name, @JsonProperty("country_code") String countryCode, Double latitude,
                                 Double longitude) {
}
