package org.vic8b.cityservice.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.vic8b.cityservice.dto.CityDto;
import org.vic8b.cityservice.dto.ServiceResponseDto;
import org.vic8b.cityservice.exception.client.CityNotFoundException;
import org.vic8b.cityservice.service.CityService;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
class CityControllerTest {
    @Autowired
    MockMvc mvc;
    @MockitoBean
    CityService cityService;

    @Test
    void getCityInfo_WithExistingInfo_AnsweredWithCityData() throws Exception {
        // given
        String city = "Test";
        ServiceResponseDto<CityDto> serviceResponse = new ServiceResponseDto<>(
                new CityDto(city, "PL", 20.00, 20.00), "Open-Meteo Geocoding");
        when(cityService.getCityInfo("Test")).thenReturn(serviceResponse);

        // when + then
        mvc.perform(get("/internal/city").param("query", city))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("Test"))
                .andExpect(jsonPath("$.data.country").value("PL"))
                .andExpect(jsonPath("$.data.lat").value("20.0"))
                .andExpect(jsonPath("$.data.lon").value("20.0"))
                .andExpect(jsonPath("$.source").value("Open-Meteo Geocoding"));
    }

    @Test
    void getCityInfo_WithNotExistingInfo_AnsweredWithNotFoundStatus() throws Exception {
        //given
        String city = "Test";
        when(cityService.getCityInfo(city)).thenThrow(new CityNotFoundException("Test"));

        // when + then
        mvc.perform(get("/internal/city").param("query", city))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("City not found: Test"))
                .andExpect(jsonPath("$.httpCode").value(404))
                .andExpect(jsonPath("$.timestamp").exists());
    }
}
