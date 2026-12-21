package org.vic8b.weatherservice.exception;

import org.springframework.http.HttpStatus;

public class WeatherForecastClientException extends WeatherServiceException {
    public WeatherForecastClientException(String message, HttpStatus status) {
        super(message, status);
    }
}
