package org.vic8b.infoservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.vic8b.infoservice.config.FeignAttractionsClientConfig;
import org.vic8b.infoservice.dto.client.attraction.AttractionDetailsDto;
import org.vic8b.infoservice.dto.client.attraction.AttractionResultDto;

import java.util.List;

@FeignClient(name = "AttractionsClient", configuration = FeignAttractionsClientConfig.class)
public interface AttractionsClient {
    @GetMapping("{language}/places/radius")
    List<AttractionResultDto> searchAttractions(@PathVariable String language, @RequestParam Double lat,
                                                @RequestParam Double lon, @RequestParam Integer radius,
                                                @RequestParam Long limit, @RequestParam Integer rate,
                                                @RequestParam String format, @RequestParam("apikey") String apikey);

    @GetMapping("{language}/places/xid/{xid}")
    AttractionDetailsDto getAttractionDetails(@PathVariable String language, @PathVariable String xid,
                                              @RequestParam("apikey") String apiKey);
}
