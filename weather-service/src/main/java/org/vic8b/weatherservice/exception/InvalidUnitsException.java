package org.vic8b.weatherservice.exception;

import org.springframework.http.HttpStatus;

public class InvalidUnitsException extends WeatherServiceException {
    public InvalidUnitsException(String message) {
        super(message, HttpStatus.BAD_REQUEST);
    }
}
