package org.vic8b.cityservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.vic8b.cityservice.dto.CityDto;
import org.vic8b.cityservice.dto.ServiceResponseDto;
import org.vic8b.cityservice.service.CityService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/internal/city")
public class CityController {
    private final CityService cityService;

    @GetMapping
    public ServiceResponseDto<CityDto> getCityInfo(@RequestParam String query) {
        return cityService.getCityInfo(query);
    }
}
