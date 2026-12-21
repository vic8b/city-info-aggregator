package org.vic8b.infoservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.vic8b.infoservice.client.AttractionsClient;
import org.vic8b.infoservice.dto.client.attraction.AttractionResultDto;
import org.vic8b.infoservice.dto.local.AttractionDto;
import org.vic8b.infoservice.dto.local.ServiceResponseDto;
import org.vic8b.infoservice.mapper.AttractionsMapper;
import org.vic8b.infoservice.model.OpenTripMapLanguage;

import java.util.List;

import static org.vic8b.infoservice.constant.AttractionConstants.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class InfoService {
    private final AttractionsClient attractionsClient;
    private final AttractionsMapper attractionsMapper;

    @Value("${opentripmap.api-key}")
    private String apiKey;

    public ServiceResponseDto<List<AttractionDto>> getAttractionInfo(Double lat, Double lon, String lang, Long limit) {
        log.info("Finding attractions for latitude: {}, longitude: {}, lang: {}, limit: {}", lat, lon, lang, limit);
        String language = OpenTripMapLanguage.fromValue(lang).getCode();
        List<AttractionResultDto> attractionResultDtos = attractionsClient.searchAttractions(language, lat, lon, RADIUS,
                limit, RATE, FORMAT, apiKey);
        log.info("Found {} attraction result for latitude: {}, longitude: {}", attractionResultDtos.size(), lat, lon);
        List<AttractionDto> attractions = attractionResultDtos.stream()
                .map(AttractionResultDto::xid)
                .map(xid -> attractionsClient.getAttractionDetails(language, xid, apiKey))
                .map(attractionsMapper::toAttractionDto)
                .toList();
        return new ServiceResponseDto<>(attractions, SOURCE);
    }
}
