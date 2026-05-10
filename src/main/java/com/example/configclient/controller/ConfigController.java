package com.example.configclient.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class ConfigController {

    @Value("${my.parameter:default-value}")
    private String myParameter;

    @Value("${app.name:Unknown}")
    private String appName;

    @Value("${environment:unknown}")
    private String environment;

    @GetMapping("/config")
    public Map<String, String> getConfig() {
        return Map.of(
            "my.parameter", myParameter,
            "app.name", appName,
            "environment", environment
        );
    }

    @GetMapping("/config/param")
    public String getMyParameter() {
        return myParameter;
    }
}
