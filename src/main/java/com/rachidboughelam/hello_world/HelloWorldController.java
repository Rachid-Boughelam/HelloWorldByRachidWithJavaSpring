package com.rachidboughelam.hello_world;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

    @GetMapping("/hello") // Maps to /api/users/details
    public String helloWorld() {
        return "Bonjour !";
    }
}
