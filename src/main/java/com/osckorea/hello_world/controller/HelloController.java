package com.osckorea.hello_world;

import java.util.Map;
import com.osckorea.hello_world.service.HelloService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final HelloService helloService;

    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping("/hello")
    public String hello() {
        return helloService.getHelloMessage();
    }

    @GetMapping("/version")
    public Map<String, String> version() {
        return helloService.getVersionInfo();
    }
}
