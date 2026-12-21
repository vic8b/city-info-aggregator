package org.vic8b.gatewayservice.dto;

public record ServiceResponseDto<T>(T data, String source) {
}
