package org.vic8b.cityservice.exception;

import org.springframework.http.HttpStatus;

public class CityNotFoundException extends CityServiceException {
    public CityNotFoundException(String query) {
        super("City not found: " + query, HttpStatus.NOT_FOUND);
    }
}
