package org.vic8b.cityservice.config;

import feign.Retryer;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.vic8b.cityservice.decoder.GeocodingErrorDecoder;

public class FeignGeocodingClientConfig {
    @Bean
    ErrorDecoder geocodingErrorDecoder() {
        return new GeocodingErrorDecoder();
    }

    @Bean
    Retryer geocodingRetryer() {
        return new Retryer.Default(500L, 2000L, 2);
    }
}
