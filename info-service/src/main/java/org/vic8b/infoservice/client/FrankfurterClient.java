package org.vic8b.infoservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.vic8b.infoservice.config.FeignFrankfurterClientConfig;
import org.vic8b.infoservice.dto.client.fx.FxRateResponseDto;

import java.util.List;

@FeignClient(name = "FrankfurterClient", configuration = FeignFrankfurterClientConfig.class)
public interface FrankfurterClient {
    @GetMapping
    List<FxRateResponseDto> getRates(@RequestParam String base, @RequestParam String quotes);
}
