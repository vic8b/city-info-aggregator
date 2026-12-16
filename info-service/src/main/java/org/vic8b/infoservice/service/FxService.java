package org.vic8b.infoservice.service;

import org.springframework.stereotype.Service;
import org.vic8b.infoservice.dto.local.FxDto;

import java.math.BigDecimal;
import java.util.Map;

@Service
public class FxService {
    // TODO: Replace stub data with external API integration.
    public FxDto getFxInfo(String country) {
        return new FxDto(
                "PLN",
                Map.of(
                        "EUR", new BigDecimal("0.23"),
                        "USD", new BigDecimal("0.25")
                ),
                "stub"
        );
    }
}
