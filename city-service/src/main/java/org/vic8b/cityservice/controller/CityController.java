package org.vic8b.cityservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.vic8b.cityservice.dto.CityDto;
import org.vic8b.cityservice.dto.ErrorMessageDto;
import org.vic8b.cityservice.dto.ServiceResponseDto;
import org.vic8b.cityservice.service.CityService;

@Tag(name = "Cities", description = "City information endpoint")
@RestController
@RequiredArgsConstructor
@RequestMapping("/internal/city")
public class CityController {
    private final CityService cityService;

    @Operation(summary = "Get city information for given query")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully gathered city information"),
            @ApiResponse(responseCode = "404", description = "City not found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected internal error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "502", description = "Geocoding API communication failed",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "503", description = "Geocoding API temporarily unavailable",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
    })
    @GetMapping
    public ServiceResponseDto<CityDto> getCityInfo(@RequestParam String query) {
        return cityService.getCityInfo(query);
    }
}
