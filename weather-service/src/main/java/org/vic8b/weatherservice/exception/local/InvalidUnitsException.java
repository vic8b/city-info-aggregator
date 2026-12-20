package org.vic8b.weatherservice.exception.local;

import org.springframework.http.HttpStatus;
import org.vic8b.weatherservice.exception.WeatherServiceException;

public class InvalidUnitsException extends WeatherServiceException {
    public InvalidUnitsException(String message) {
        super(message, HttpStatus.BAD_REQUEST);
    }
}
