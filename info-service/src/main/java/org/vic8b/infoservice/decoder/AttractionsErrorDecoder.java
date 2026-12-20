package org.vic8b.infoservice.decoder;

import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.vic8b.infoservice.exception.AttractionsClientException;

@Slf4j
public class AttractionsErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String methodKey, Response response) {
        HttpStatus httpStatus = HttpStatus.valueOf(response.status());
        log.warn("OpenTripMap client error. Method: {}, Status: {}", methodKey, httpStatus);
        return switch (httpStatus) {
            case UNAUTHORIZED, FORBIDDEN -> new AttractionsClientException("OpenTripMap authentication or authorization" +
                    " failed", HttpStatus.BAD_GATEWAY);
            case TOO_MANY_REQUESTS, SERVICE_UNAVAILABLE -> new AttractionsClientException("OpenTripMap is temporarily" +
                    " unavailable", HttpStatus.SERVICE_UNAVAILABLE);
            default -> new AttractionsClientException("Unexpected error occurred while communicating with OpenTripMap API",
                    HttpStatus.BAD_GATEWAY);
        };
    }
}
