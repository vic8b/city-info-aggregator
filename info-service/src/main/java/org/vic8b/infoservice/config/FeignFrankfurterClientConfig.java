package org.vic8b.infoservice.config;

import feign.Retryer;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.vic8b.infoservice.decoder.FrankfurterErrorDecoder;

public class FeignFrankfurterClientConfig {
    @Bean
    ErrorDecoder frankfurterErrorDecoder() {
        return new FrankfurterErrorDecoder();
    }

    @Bean
    Retryer frankfurterRetryer() {
        return new Retryer.Default(500L, 2000L, 2);
    }
}
