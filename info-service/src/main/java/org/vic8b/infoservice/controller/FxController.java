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
import org.vic8b.infoservice.dto.local.FxDto;
import org.vic8b.infoservice.service.FxService;

@Tag(name = "Exchange", description = "Get currency information based on city location")
@RestController
@RequiredArgsConstructor
@RequestMapping("/internal/fx")
public class FxController {
    private final FxService fxService;

    @Operation(summary = "Get exchange rates")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully gathered currency information"),
            @ApiResponse(responseCode = "400", description = "Invalid country code",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "422", description = "Local currency not found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected internal error",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "502", description = "Frankfurter API communication failed",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
            @ApiResponse(responseCode = "503", description = "Frankfurter API temporarily unavailable",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorMessageDto.class))),
    })
    @GetMapping
    public FxDto getFxInfo(@RequestParam String country) {
        return fxService.getFxInfo(country);
    }
}
