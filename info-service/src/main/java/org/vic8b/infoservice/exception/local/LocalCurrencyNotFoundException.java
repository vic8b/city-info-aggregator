package org.vic8b.infoservice.exception.local;

import org.springframework.http.HttpStatus;
import org.vic8b.infoservice.exception.InfoServiceException;

public class LocalCurrencyNotFoundException extends InfoServiceException {
    public LocalCurrencyNotFoundException(String country) {
        super("Local currency not found for country " + country, HttpStatus.UNPROCESSABLE_CONTENT);
    }
}
