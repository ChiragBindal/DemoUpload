package com.example.check_intest.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.constraints.NotBlank;

@RestController 
@Validated
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "Hello World";
    }
    
    @GetMapping("/test2")
    public String test2(@RequestParam @NotBlank String name) {
        return "Hello World 2 " + name;
    }
}
