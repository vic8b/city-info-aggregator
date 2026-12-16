package org.vic8b.infoservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.vic8b.infoservice.dto.local.FxDto;
import org.vic8b.infoservice.service.FxService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/internal/fx")
public class FxController {
    private final FxService fxService;

    @GetMapping
    public FxDto getFxInfo(@RequestParam String country) {
        return fxService.getFxInfo(country);
    }
}
