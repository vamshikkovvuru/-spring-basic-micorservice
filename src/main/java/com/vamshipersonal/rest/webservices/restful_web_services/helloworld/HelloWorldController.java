package com.vamshipersonal.rest.webservices.restful_web_services.helloworld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

    @GetMapping("/")
    public String basic(){
        return "Home--page";
    }

    @GetMapping("/hello-world")
    public String helloWorld() {
        return "Hello-World";
    }
}
