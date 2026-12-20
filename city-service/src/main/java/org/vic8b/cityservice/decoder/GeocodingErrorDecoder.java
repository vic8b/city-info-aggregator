package org.vic8b.cityservice.decoder;

import feign.FeignException;
import feign.Response;
import feign.RetryableException;
import feign.codec.ErrorDecoder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.vic8b.cityservice.exception.GeocodingClientException;
import org.vic8b.cityservice.exception.local.GeocodingErrorException;

@Slf4j
public class GeocodingErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String methodKey, Response response) {
        FeignException exception = FeignException.errorStatus(methodKey, response);
        HttpStatus httpStatus = HttpStatus.valueOf(response.status());
        log.warn("Geocoding client error. Method: {}, Status: {}", methodKey, httpStatus);
        return switch (httpStatus) {
            case BAD_REQUEST -> new GeocodingErrorException("Geocoding error occurred");
            case SERVICE_UNAVAILABLE -> new RetryableException(response.status(), exception.getMessage(),
                    response.request().httpMethod(), exception, (Long) null, response.request());
            default -> new GeocodingClientException("Unexpected error occurred while communicating with Geocoding API",
                    HttpStatus.BAD_GATEWAY);
        };
    }
}
