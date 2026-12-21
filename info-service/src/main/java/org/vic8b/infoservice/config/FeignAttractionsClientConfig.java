package org.vic8b.infoservice.config;

import feign.Retryer;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.vic8b.infoservice.decoder.AttractionsErrorDecoder;

public class FeignAttractionsClientConfig {
    @Bean
    ErrorDecoder attractionsErrorDecoder() {
        return new AttractionsErrorDecoder();
    }

    @Bean
    Retryer attractionsRetryer() {
        return Retryer.NEVER_RETRY;
    }
}
