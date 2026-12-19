package org.vic8b.weatherservice.exception.client;

import org.springframework.http.HttpStatus;
import org.vic8b.weatherservice.exception.WeatherForecastClientException;

public class WeatherForecastErrorException extends WeatherForecastClientException {
    public WeatherForecastErrorException(String message) {
        super(message, HttpStatus.BAD_GATEWAY);
    }
}
