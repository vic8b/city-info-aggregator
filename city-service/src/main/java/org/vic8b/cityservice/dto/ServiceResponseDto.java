package org.vic8b.cityservice.dto;

public record ServiceResponseDto<T>(T data, String source) {
}
