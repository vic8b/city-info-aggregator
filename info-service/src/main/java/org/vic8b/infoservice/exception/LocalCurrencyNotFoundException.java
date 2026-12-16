package org.vic8b.infoservice.exception;

import org.springframework.http.HttpStatus;

public class LocalCurrencyNotFoundException extends InfoServiceException {
    public LocalCurrencyNotFoundException(String country) {
        super("Local currency not found for country " + country, HttpStatus.UNPROCESSABLE_CONTENT);
    }
}
