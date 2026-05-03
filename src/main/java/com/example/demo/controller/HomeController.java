package com.example.demo.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import reactor.core.publisher.Mono;

@Controller
public class HomeController {

    /**
     * Home page endpoint (GET).
     * Returns a sample HTML page from the resources folder.
     */
    @GetMapping("/")
    @ResponseBody
    public Mono<Resource> index() {
        return Mono.just(new ClassPathResource("templates/home.html"));
    }
}
