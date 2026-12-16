package org.vic8b.cityservice.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class CityServiceException extends RuntimeException {
    private final HttpStatus status;

    public CityServiceException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}
