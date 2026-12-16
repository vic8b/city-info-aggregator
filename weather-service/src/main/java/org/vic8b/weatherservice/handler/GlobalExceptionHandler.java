package org.vic8b.weatherservice.handler;

import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.vic8b.weatherservice.dto.ErrorMessageDto;
import org.vic8b.weatherservice.exception.WeatherServiceException;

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

    @ExceptionHandler(WeatherServiceException.class)
    public ErrorMessageDto handleWeatherServiceException(WeatherServiceException exception, HttpServletResponse response) {
        int exceptionStatusValue = exception.getStatus().value();
        response.setStatus(exceptionStatusValue);
        log.warn("Weather Service exception handled: type={}, message={}", exception.getClass().getSimpleName(), exception.getMessage());
        return ErrorMessageDto.of(exception.getMessage(), exceptionStatusValue, Instant.now().toString());
    }
}
