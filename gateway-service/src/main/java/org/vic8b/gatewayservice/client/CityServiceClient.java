package org.vic8b.gatewayservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.vic8b.gatewayservice.dto.ServiceResponseDto;
import org.vic8b.gatewayservice.dto.city.CityDto;

@FeignClient(name = "CityServiceClient")
public interface CityServiceClient {
    @GetMapping("/internal/city")
    ServiceResponseDto<CityDto> getCity(@RequestParam String query);
}