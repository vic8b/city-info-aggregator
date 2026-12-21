package org.vic8b.infoservice.resolver;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.vic8b.infoservice.exception.local.InvalidCountryCodeException;
import org.vic8b.infoservice.exception.local.LocalCurrencyNotFoundException;

import java.util.Currency;
import java.util.Locale;
import java.util.stream.Collectors;

import static org.vic8b.infoservice.constant.FxConstants.TARGET_CURRENCIES;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CurrencyResolver {
    private static final String COUNTRY_CODE_REGEX = "[A-Za-z]{2}";

    public static String resolveLocalCurrency(String country) {
        validateCountryCode(country);
        Currency currency = getCurrency(country);
        if (currency == null) {
            throw new LocalCurrencyNotFoundException(country);
        }
        return currency.getCurrencyCode();
    }

    public static String resolveTargetCurrencies(String localCurrency) {
        return TARGET_CURRENCIES.stream()
                .filter(currency -> !currency.equalsIgnoreCase(localCurrency))
                .collect(Collectors.joining(","));
    }

    private static Currency getCurrency(String country) {
        try {
            return Currency.getInstance(Locale.of("", country));
        } catch (IllegalArgumentException exception) {
            throw new InvalidCountryCodeException(country);
        }
    }

    private static void validateCountryCode(String country) {
        if (country == null || !country.matches(COUNTRY_CODE_REGEX)) {
            throw new InvalidCountryCodeException(country);
        }
    }
}
