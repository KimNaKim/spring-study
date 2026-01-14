package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;



@RestController
public class GoodController {

    @GetMapping("/init")
    public String init(){
        return "<h1>ok</h1>";
    }

    @GetMapping("/user")
    public String user() {
        return "<h1>Gildong</h1>";
    }

    @PostMapping("/Hello")
    public String Hello() {
        return "<h1>Hello</h1>";
    }
    
    
}
