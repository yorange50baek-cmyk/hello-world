package com.osckorea.hello_world.service;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class HelloService {

    private final String appName;
    private final String appVersion;

    public HelloService(
            @Value("${app.name:springboot-hello}") String appName,
            @Value("${app.version:1.0.0}") String appVersion) {
        this.appName = appName;
        this.appVersion = appVersion;
    }

    public String getHelloMessage() {
        return "Hello World";
    }

    public Map<String, String> getVersionInfo() {
        return Map.of(
                "app", appName,
                "version", appVersion
        );
    }
}
