package org.vic8b.infoservice.exception;

import org.springframework.http.HttpStatus;

public class AttractionsClientException extends InfoServiceException {
    public AttractionsClientException(String message, HttpStatus status) {
        super(message, status);
    }
}
