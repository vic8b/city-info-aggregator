package org.vic8b.weatherservice.config;

import feign.Retryer;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.vic8b.weatherservice.decoder.WeatherForecastErrorDecoder;

public class FeignWeatherForecastClientConfig {
    @Bean
    ErrorDecoder weatherForecastErrorDecoder() {
        return new WeatherForecastErrorDecoder();
    }

    @Bean
    Retryer weatherForecastRetryer() {
        return new Retryer.Default(500L, 2000L, 2);
    }
}
