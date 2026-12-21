package org.vic8b.infoservice.dto.client.fx;

import java.math.BigDecimal;

public record FxRateResponseDto(String quote, BigDecimal rate) {
}
