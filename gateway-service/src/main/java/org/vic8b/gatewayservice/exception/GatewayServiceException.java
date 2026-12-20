package org.vic8b.gatewayservice.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class GatewayServiceException extends RuntimeException {
    private final HttpStatus status;

    public GatewayServiceException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}
