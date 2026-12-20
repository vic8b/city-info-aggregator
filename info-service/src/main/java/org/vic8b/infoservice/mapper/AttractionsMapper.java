package org.vic8b.infoservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.vic8b.infoservice.dto.client.attraction.AttractionDetailsDto;
import org.vic8b.infoservice.dto.local.AttractionDto;

@Mapper(componentModel = "spring")
public interface AttractionsMapper {
    @Mapping(target = "title", source = "name")
    @Mapping(target = "snippet", source = "wikipediaExtracts.text")
    @Mapping(target = "url", source = "wikipedia")
    @Mapping(target = "imageUrl", source = "preview.source")
    AttractionDto toAttractionDto(AttractionDetailsDto result);
}
