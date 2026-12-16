package org.vic8b.infoservice.exception;

import org.springframework.http.HttpStatus;

public class InvalidCountryCodeException extends InfoServiceException {
    public InvalidCountryCodeException(String country) {
        super("Invalid country code: " + country, HttpStatus.BAD_REQUEST);
    }
}
