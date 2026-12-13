package org.vic8b.cityservice.service;

import org.springframework.stereotype.Service;
import org.vic8b.cityservice.dto.CityDto;

@Service
public class CityService {
    // TODO: Replace stub data with external API integration.
    public CityDto getCityInfo(String query) {
        return new CityDto("Kraków", "PL", 50.0614, 19.9383);
    }
}
