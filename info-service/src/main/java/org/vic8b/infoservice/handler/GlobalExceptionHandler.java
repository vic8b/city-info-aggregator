package org.vic8b.infoservice.handler;

import feign.FeignException;
import feign.RetryableException;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.vic8b.infoservice.dto.ErrorMessageDto;
import org.vic8b.infoservice.exception.InfoServiceException;

import java.time.Instant;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ErrorMessageDto handleUnexpectedException(Exception exception, HttpServletResponse response) {
        int exceptionStatusValue = HttpStatus.INTERNAL_SERVER_ERROR.value();
        response.setStatus(exceptionStatusValue);
        log.error("Unexpected error. Type: {}", exception.getClass().getSimpleName());
        return ErrorMessageDto.of("Unknown error", exceptionStatusValue, Instant.now().toString());
    }

    @ExceptionHandler(InfoServiceException.class)
    public ErrorMessageDto handleInfoServiceException(InfoServiceException exception, HttpServletResponse response) {
        int exceptionStatusValue = exception.getStatus().value();
        response.setStatus(exceptionStatusValue);
        log.warn("Info Service exception handled: type={}, message={}", exception.getClass().getSimpleName(), exception.getMessage());
        return ErrorMessageDto.of(exception.getMessage(), exceptionStatusValue, Instant.now().toString());
    }

    @ExceptionHandler(RetryableException.class)
    public ErrorMessageDto handleRetryableException(RetryableException exception, HttpServletResponse response) {
        HttpStatus status = exception.status() == HttpStatus.SERVICE_UNAVAILABLE.value()
                ? HttpStatus.SERVICE_UNAVAILABLE : HttpStatus.BAD_GATEWAY;
        int exceptionStatusValue = status.value();
        response.setStatus(exceptionStatusValue);
        log.error("External API request failed. Status: {}, Type: {}", exception.status(), exception.getClass().getSimpleName());
        return ErrorMessageDto.of("External API is temporarily unavailable", exceptionStatusValue,
                Instant.now().toString());
    }

    @ExceptionHandler(FeignException.class)
    public ErrorMessageDto handleFeignException(FeignException exception, HttpServletResponse response) {
        int status = HttpStatus.BAD_GATEWAY.value();
        response.setStatus(status);
        log.error("External API request failed. Status: {}, Type: {}", exception.status(), exception.getClass().getSimpleName());
        return ErrorMessageDto.of("External API communication failed", status,
                Instant.now().toString());
    }
}
