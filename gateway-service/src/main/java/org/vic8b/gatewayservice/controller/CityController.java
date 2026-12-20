package org.vic8b.gatewayservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.vic8b.gatewayservice.dto.AggregatedCityDto;
import org.vic8b.gatewayservice.dto.ErrorMessageDto;
import org.vic8b.gatewayservice.service.CityAggregationService;

@Tag(name = "Cities", description = "City info aggregation endpoint")
@RestController
@RequiredArgsConstructor
public class CityController {
    private final CityAggregationService cityAggregationService;

    @Operation(summary = "Get aggregated city info")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully aggregated city information"),
            @ApiResponse(responseCode = "400", description = "Invalid request",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "404", description = "City not found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "422", description = "Local currency not found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected internal error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "502", description = "Microservice communication failed",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "503", description = "Microservice temporarily unavailable",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class)))
    })
    @GetMapping("/api/cities/{city}")
    public AggregatedCityDto getCityInfo(@PathVariable String city, @RequestParam(defaultValue = "pl") String lang,
                                         @RequestParam(defaultValue = "metric") String units) {
        return cityAggregationService.getCityInfo(city, lang, units);
    }
}
