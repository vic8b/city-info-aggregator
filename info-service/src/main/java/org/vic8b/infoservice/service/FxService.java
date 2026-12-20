package org.vic8b.infoservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.vic8b.infoservice.client.FrankfurterClient;
import org.vic8b.infoservice.dto.client.fx.FxRateResponseDto;
import org.vic8b.infoservice.dto.local.FxDto;
import org.vic8b.infoservice.exception.local.InvalidCountryCodeException;
import org.vic8b.infoservice.exception.local.LocalCurrencyNotFoundException;
import org.vic8b.infoservice.mapper.FxMapper;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class FxService {
    private static final List<String> TARGET_CURRENCIES = List.of("PLN", "EUR", "USD");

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

    private String resolveLocalCurrency(String country) {
        if (country == null || !country.matches("[A-Za-z]{2}")) {
            throw new InvalidCountryCodeException(country);
        }
        Currency currency;
        try {
            currency = Currency.getInstance(Locale.of("", country));
        } catch (IllegalArgumentException exception) {
            throw new InvalidCountryCodeException(country);
        }
        if (currency == null) {
            throw new LocalCurrencyNotFoundException(country);
        }
        return currency.getCurrencyCode();
    }

    private String resolveTargetCurrencies(String localCurrency) {
        return TARGET_CURRENCIES.stream()
                .filter(currency -> !currency.equalsIgnoreCase(localCurrency))
                .collect(Collectors.joining(","));
    }
}
