package org.vic8b.infoservice.dto.local;

public record ServiceResponseDto<T>(T data, String source) {
}
