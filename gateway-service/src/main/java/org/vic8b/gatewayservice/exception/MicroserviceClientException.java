package org.vic8b.gatewayservice.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class MicroserviceClientException extends GatewayServiceException {
    private final String service;

    public MicroserviceClientException(String message, HttpStatus status, String service) {
        super(message, status);
        this.service = service;
    }
}
