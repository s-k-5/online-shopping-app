package com.sk.api_gateway.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
public class FallbackController {

    @RequestMapping("/fallback")
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public String fallback() {
        log.error("Fallback triggered in Gateway...");
        return "Service temporarily unavailable. Gateway fallback executed.";
    }
}
