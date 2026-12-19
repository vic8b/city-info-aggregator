package org.vic8b.cityservice.exception.client;

import org.springframework.http.HttpStatus;
import org.vic8b.cityservice.exception.CityServiceException;

public class CityNotFoundException extends CityServiceException {
    public CityNotFoundException(String query) {
        super("City not found: " + query, HttpStatus.NOT_FOUND);
    }
}
