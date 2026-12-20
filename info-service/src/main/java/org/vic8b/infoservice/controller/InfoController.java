package org.vic8b.infoservice.controller;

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
import org.vic8b.infoservice.dto.ErrorMessageDto;
import org.vic8b.infoservice.dto.local.AttractionDto;
import org.vic8b.infoservice.dto.local.ServiceResponseDto;
import org.vic8b.infoservice.service.InfoService;

import java.util.List;

@Tag(name = "Attraction info", description = "City attraction data endpoint")
@RestController
@RequiredArgsConstructor
@RequestMapping("/internal/info")
public class InfoController {
    private final InfoService infoService;

    @Operation(summary = "Get gathered attractions info")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully gathered attractions information"),
            @ApiResponse(responseCode = "500", description = "Unexpected internal error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "502", description = "OpenTripMap API communication failed",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "503", description = "OpenTripMap API temporarily unavailable",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
    })
    @GetMapping
    public ServiceResponseDto<List<AttractionDto>> getAttractionInfo(@RequestParam Double lat, @RequestParam Double lon,
                                                               @RequestParam(defaultValue = "pl") String lang,
                                                               @RequestParam(defaultValue = "3") Long limit) {
        return infoService.getAttractionInfo(lat, lon, lang, limit);
    }
}
