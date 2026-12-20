package org.vic8b.cityservice.exception.local;

import org.springframework.http.HttpStatus;
import org.vic8b.cityservice.exception.GeocodingClientException;

public class GeocodingErrorException extends GeocodingClientException {
    public GeocodingErrorException(String message) {
        super(message, HttpStatus.BAD_GATEWAY);
    }
}
