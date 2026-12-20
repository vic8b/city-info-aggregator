package org.vic8b.gatewayservice.decoder;

import feign.FeignException;
import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.vic8b.gatewayservice.dto.ErrorMessageDto;
import org.vic8b.gatewayservice.exception.MicroserviceClientException;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
@RequiredArgsConstructor
public class MicroserviceErrorDecoder implements ErrorDecoder {
    private final JsonMapper jsonMapper;

    @Override
    public Exception decode(String methodKey, Response response) {
        FeignException exception = FeignException.errorStatus(methodKey, response);
        HttpStatus httpStatus = HttpStatus.valueOf(response.status());
        String service = methodKey.split("#", 2)[0];
        log.warn("External client error. Method: {}, Status: {}", methodKey, httpStatus);
        return switch (httpStatus) {
            case BAD_REQUEST, NOT_FOUND, UNPROCESSABLE_CONTENT, BAD_GATEWAY, SERVICE_UNAVAILABLE, GATEWAY_TIMEOUT ->
                    new MicroserviceClientException(extractMessage(exception), httpStatus, service);
            default -> new MicroserviceClientException("Unexpected error occurred while communicating with a microservice",
                    HttpStatus.BAD_GATEWAY, service) {
            };
        };
    }

    private String extractMessage(FeignException exception) {
        try {
            ErrorMessageDto error = jsonMapper.readValue(exception.contentUTF8(), ErrorMessageDto.class);
            return error != null && error.message() != null ? error.message() : "Microservice request failed";
        } catch (JacksonException e) {
            return "Microservice request failed";
        }
    }
}
