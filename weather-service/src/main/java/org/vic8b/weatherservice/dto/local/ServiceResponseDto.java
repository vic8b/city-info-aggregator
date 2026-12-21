package org.vic8b.weatherservice.dto.local;

public record ServiceResponseDto<T>(T data, String source) {
}
