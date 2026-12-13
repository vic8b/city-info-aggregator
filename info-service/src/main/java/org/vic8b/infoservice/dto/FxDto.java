package org.vic8b.infoservice.dto;

import java.math.BigDecimal;
import java.util.Map;

public record FxDto(String localCurrency, Map<String, BigDecimal> rates, String source) {
}
