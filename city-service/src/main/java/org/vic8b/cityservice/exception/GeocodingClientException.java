package org.vic8b.cityservice.exception;

import org.springframework.http.HttpStatus;

public class GeocodingClientException extends CityServiceException {
    public GeocodingClientException(String message, HttpStatus status) {
        super(message, status);
    }
}
