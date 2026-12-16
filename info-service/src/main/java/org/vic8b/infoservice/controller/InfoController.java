package org.vic8b.infoservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.vic8b.infoservice.dto.local.AttractionDto;
import org.vic8b.infoservice.dto.local.ServiceResponseDto;
import org.vic8b.infoservice.service.InfoService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/internal/info")
public class InfoController {
    private final InfoService infoService;

    @GetMapping
    public ServiceResponseDto<List<AttractionDto>> getAttractionInfo(@RequestParam Double lat, @RequestParam Double lon,
                                                               @RequestParam(defaultValue = "pl") String lang,
                                                               @RequestParam(defaultValue = "3") Long limit) {
        return infoService.getAttractionInfo(lat, lon, lang, limit);
    }
}
