package com.hakan.orderpayment.notificationservice.web;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InternalInfoController {

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${server.port}")
    private String port;

    @GetMapping("/internal/info")
    public Map<String, Object> info() {
        return Map.of(
                "service", applicationName,
                "port", port,
                "status", "placeholder-ready",
                "message", "Business features will be implemented in the next roadmap steps."
        );
    }
}
