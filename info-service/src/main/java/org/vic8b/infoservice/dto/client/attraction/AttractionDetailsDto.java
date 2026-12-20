package org.vic8b.infoservice.dto.client.attraction;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AttractionDetailsDto(String name, String wikipedia,
                                   @JsonProperty("wikipedia_extracts") WikipediaExtractsDto wikipediaExtracts,
                                   PreviewDto preview) {
}
