package org.vic8b.weatherservice.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class WeatherConstants {
    public static final String CURRENT_PARAMS = "temperature_2m,apparent_temperature,weather_code";
    public static final String HOURLY_PARAMS = "temperature_2m";
    public static final int FORECAST_HOURS = 6;
    public static final String TIMEZONE = "GMT";
    public static final String SOURCE = "Open-Meteo Weather";
}
