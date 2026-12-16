package org.vic8b.infoservice.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class InfoServiceException extends RuntimeException {
  private final HttpStatus status;
    public InfoServiceException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}
