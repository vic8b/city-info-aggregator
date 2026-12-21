package org.vic8b.infoservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.vic8b.infoservice.client.FrankfurterClient;
import org.vic8b.infoservice.dto.client.fx.FxRateResponseDto;
import org.vic8b.infoservice.dto.local.FxDto;
import org.vic8b.infoservice.mapper.FxMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.vic8b.infoservice.constant.FxConstants.TARGET_CURRENCIES;
import static org.vic8b.infoservice.resolver.CurrencyResolver.resolveLocalCurrency;
import static org.vic8b.infoservice.resolver.CurrencyResolver.resolveTargetCurrencies;

@Service
@RequiredArgsConstructor
@Slf4j
public class FxService {
    private final FrankfurterClient frankfurterClient;
    private final FxMapper fxMapper;

    public FxDto getFxInfo(String country) {
        String localCurrency = resolveLocalCurrency(country);
        String quotes = resolveTargetCurrencies(localCurrency);
        log.info("Fetching exchange rates for currency: {}, quotes: {}", localCurrency, quotes);
        List<FxRateResponseDto> response = frankfurterClient.getRates(localCurrency, quotes);
        Map<String, BigDecimal> rates = fxMapper.toRates(response);
        if (TARGET_CURRENCIES.contains(localCurrency)) {
            rates.put(localCurrency, BigDecimal.ONE);
        }
        log.info("Found {} exchange rates for currency: {}", rates.size(), localCurrency);
        return fxMapper.toFxDto(localCurrency, rates);
    }
}
