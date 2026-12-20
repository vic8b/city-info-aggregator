package org.vic8b.cityservice.handler;

import feign.RetryableException;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.vic8b.cityservice.dto.ErrorMessageDto;
import org.vic8b.cityservice.exception.CityServiceException;

import java.time.Instant;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ErrorMessageDto handleUnexpectedException(Exception exception, HttpServletResponse response) {
        int exceptionStatusValue = HttpStatus.INTERNAL_SERVER_ERROR.value();
        response.setStatus(exceptionStatusValue);
        log.error("Unexpected error", exception);
        return ErrorMessageDto.of("Unknown error", exceptionStatusValue, Instant.now().toString());
    }

    @ExceptionHandler(CityServiceException.class)
    public ErrorMessageDto handleCityServiceException(CityServiceException exception, HttpServletResponse response) {
        int exceptionStatusValue = exception.getStatus().value();
        response.setStatus(exceptionStatusValue);
        log.warn("City Service exception handled: type={}, message={}", exception.getClass().getSimpleName(), exception.getMessage());
        return ErrorMessageDto.of(exception.getMessage(), exceptionStatusValue, Instant.now().toString());
    }

    @ExceptionHandler(RetryableException.class)
    public ErrorMessageDto handleRetryableException(RetryableException exception, HttpServletResponse response) {
        HttpStatus status = exception.status() == HttpStatus.SERVICE_UNAVAILABLE.value()
                ? HttpStatus.SERVICE_UNAVAILABLE : HttpStatus.BAD_GATEWAY;
        int exceptionStatusValue = status.value();
        response.setStatus(exceptionStatusValue);
        log.error("Geocoding API request failed. Status: {}", exception.status(), exception);
        return ErrorMessageDto.of("Geocoding API is temporarily unavailable", exceptionStatusValue,
                Instant.now().toString());
    }
}
