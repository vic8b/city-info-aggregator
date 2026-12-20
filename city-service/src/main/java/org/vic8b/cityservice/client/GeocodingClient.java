package org.vic8b.cityservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.vic8b.cityservice.config.FeignGeocodingClientConfig;
import org.vic8b.cityservice.dto.GeocodingResponseDto;

@FeignClient(name = "GeocodingClient", configuration = FeignGeocodingClientConfig.class)
public interface GeocodingClient {
    @GetMapping
    GeocodingResponseDto search(@RequestParam String name, @RequestParam int count);
}
