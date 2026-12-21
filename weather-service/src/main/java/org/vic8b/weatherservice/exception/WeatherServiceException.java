package org.vic8b.weatherservice.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class WeatherServiceException extends RuntimeException {
    private final HttpStatus status;

    public WeatherServiceException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}
