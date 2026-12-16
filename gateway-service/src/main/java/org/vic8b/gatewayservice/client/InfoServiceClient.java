package org.vic8b.gatewayservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.vic8b.gatewayservice.dto.ServiceResponseDto;
import org.vic8b.gatewayservice.dto.info.AttractionDto;
import org.vic8b.gatewayservice.dto.info.FxDto;

import java.util.List;

@FeignClient(name = "InfoServiceClient")
public interface InfoServiceClient {
    @GetMapping("/internal/info")
    ServiceResponseDto<List<AttractionDto>> getAttractions(@RequestParam Double lat, @RequestParam Double lon,
                                                           @RequestParam String lang, @RequestParam Long limit);

    @GetMapping("/internal/fx")
    FxDto getFx(@RequestParam String country);
}
