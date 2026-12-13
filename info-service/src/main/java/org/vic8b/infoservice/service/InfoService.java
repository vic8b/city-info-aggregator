package org.vic8b.infoservice.service;

import org.springframework.stereotype.Service;
import org.vic8b.infoservice.dto.AttractionDto;

import java.util.List;

@Service
public class InfoService {
    // TODO: Replace stub data with external API integration.
    public List<AttractionDto> getAttractionInfo(Double lat, Double lon, String lang, Long limit) {
        return List.of(new AttractionDto("Rynek główny", "Największy średniowieczny rynek w Europie.",
                "...", "..."));
    }
}
