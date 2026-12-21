package org.vic8b.weatherservice.decoder;

import feign.FeignException;
import feign.Response;
import feign.RetryableException;
import feign.codec.ErrorDecoder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.vic8b.weatherservice.exception.WeatherForecastClientException;
import org.vic8b.weatherservice.exception.client.WeatherForecastErrorException;

@Slf4j
public class WeatherForecastErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String methodKey, Response response) {
        FeignException exception = FeignException.errorStatus(methodKey, response);
        HttpStatus httpStatus = HttpStatus.valueOf(response.status());
        log.warn("Weather Forecast client error. Method: {}, Status: {}", methodKey, httpStatus);
        return switch (httpStatus) {
            case BAD_REQUEST -> new WeatherForecastErrorException("Weather Forecast error occurred");
            case SERVICE_UNAVAILABLE -> new RetryableException(response.status(), exception.getMessage(),
                    response.request().httpMethod(), exception, (Long) null, response.request());
            default -> new WeatherForecastClientException("Unexpected error occurred while communicating with Weather Forecast API",
                    HttpStatus.BAD_GATEWAY);
        };
    }
}
