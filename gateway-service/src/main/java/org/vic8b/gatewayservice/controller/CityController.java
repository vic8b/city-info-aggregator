package org.vic8b.gatewayservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.vic8b.gatewayservice.dto.AggregatedCityDto;
import org.vic8b.gatewayservice.service.CityAggregationService;

@RestController
@RequiredArgsConstructor
public class CityController {
    private final CityAggregationService cityAggregationService;

    @GetMapping("/api/cities/{city}")
    public AggregatedCityDto getCityInfo(@PathVariable String city, @RequestParam(defaultValue = "pl") String lang,
                                         @RequestParam(defaultValue = "metric") String units) {
        return cityAggregationService.getCityInfo(city, lang, units);
    }
}
