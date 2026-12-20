package org.vic8b.infoservice.exception;

import org.springframework.http.HttpStatus;

public class FrankfurterClientException extends InfoServiceException {
    public FrankfurterClientException(String message, HttpStatus status) {
        super(message, status);
    }
}
