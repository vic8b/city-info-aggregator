package org.vic8b.infoservice.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum OpenTripMapLanguage {
    ENGLISH("en"),
    RUSSIAN("ru");

    private final String code;

    public static OpenTripMapLanguage fromValue(String value) {
        return Arrays.stream(values())
                .filter(language -> language.getCode().equals(value))
                .findFirst()
                .orElse(ENGLISH);
    }
}
