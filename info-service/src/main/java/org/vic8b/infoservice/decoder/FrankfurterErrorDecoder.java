package org.vic8b.infoservice.decoder;

import feign.FeignException;
import feign.Response;
import feign.RetryableException;
import feign.codec.ErrorDecoder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.vic8b.infoservice.exception.FrankfurterClientException;

@Slf4j
public class FrankfurterErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String methodKey, Response response) {
        FeignException exception = FeignException.errorStatus(methodKey, response);
        HttpStatus httpStatus = HttpStatus.valueOf(response.status());
        log.warn("Frankfurter client error. Method: {}, Status: {}", methodKey, httpStatus);
        return switch (httpStatus) {
            case BAD_REQUEST -> new FrankfurterClientException("Frankfurter API rejected the request", HttpStatus.BAD_GATEWAY);
            case SERVICE_UNAVAILABLE -> new RetryableException(response.status(), exception.getMessage(),
                    response.request().httpMethod(), exception, (Long) null, response.request());
            default -> new FrankfurterClientException("Unexpected error occurred while communicating with Frankfurter API",
                    HttpStatus.BAD_GATEWAY);
        };
    }
}
