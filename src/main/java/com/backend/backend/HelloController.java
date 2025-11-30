package com.backend.backend;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {
    @GetMapping("/hello")
    public String sayHello() {

        System.out.println("Hello World welcome to the club ");
        return "hello";
    }
}
