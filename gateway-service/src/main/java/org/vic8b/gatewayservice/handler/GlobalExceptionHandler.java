package org.vic8b.gatewayservice.handler;

import feign.FeignException;
import feign.RetryableException;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.vic8b.gatewayservice.dto.ErrorMessageDto;
import org.vic8b.gatewayservice.exception.GatewayServiceException;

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

    @ExceptionHandler(GatewayServiceException.class)
    public ErrorMessageDto handleGatewayServiceException(GatewayServiceException exception, HttpServletResponse response) {
        int exceptionStatusValue = exception.getStatus().value();
        response.setStatus(exceptionStatusValue);
        log.warn("Gateway Service exception handled: type={}, message={}", exception.getClass().getSimpleName(), exception.getMessage());
        return ErrorMessageDto.of(exception.getMessage(), exceptionStatusValue, Instant.now().toString());
    }

    @ExceptionHandler(RetryableException.class)
    public ErrorMessageDto handleRetryableException(RetryableException exception, HttpServletResponse response) {
        HttpStatus status = HttpStatus.SERVICE_UNAVAILABLE;
        int exceptionStatusValue = status.value();
        response.setStatus(exceptionStatusValue);
        log.error("Microservice request failed. Status: {}", exception.status(), exception);
        return ErrorMessageDto.of("Microservice is temporarily unavailable", exceptionStatusValue,
                Instant.now().toString());
    }

    @ExceptionHandler(FeignException.class)
    public ErrorMessageDto handleFeignException(FeignException exception, HttpServletResponse response) {
        int status = HttpStatus.BAD_GATEWAY.value();
        response.setStatus(status);
        log.error("Microservice request failed. Status: {}, Type: {}", exception.status(), exception.getClass().getSimpleName());
        return ErrorMessageDto.of("Microservice communication failed", status,
                Instant.now().toString());
    }
}
