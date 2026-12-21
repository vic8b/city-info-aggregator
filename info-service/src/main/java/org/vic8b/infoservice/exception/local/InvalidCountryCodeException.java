package org.vic8b.infoservice.exception.local;

import org.springframework.http.HttpStatus;
import org.vic8b.infoservice.exception.InfoServiceException;

public class InvalidCountryCodeException extends InfoServiceException {
    public InvalidCountryCodeException(String country) {
        super("Invalid country code: " + country, HttpStatus.BAD_REQUEST);
    }
}
