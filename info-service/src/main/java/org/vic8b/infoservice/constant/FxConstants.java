package org.vic8b.infoservice.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class FxConstants {
    public static final List<String> TARGET_CURRENCIES = List.of("PLN", "EUR", "USD");
}
