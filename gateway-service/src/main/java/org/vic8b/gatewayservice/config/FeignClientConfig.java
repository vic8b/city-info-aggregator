package org.vic8b.gatewayservice.config;

import feign.Retryer;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.vic8b.gatewayservice.decoder.MicroserviceErrorDecoder;
import tools.jackson.databind.json.JsonMapper;

@Configuration
public class FeignClientConfig {
    @Bean
    ErrorDecoder microservicesErrorDecoder(JsonMapper jsonMapper) {
        return new MicroserviceErrorDecoder(jsonMapper);
    }

    @Bean
    Retryer microservicesRetryer() {
        return Retryer.NEVER_RETRY;
    }
}
