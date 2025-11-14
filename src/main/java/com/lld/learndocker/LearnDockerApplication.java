package com.lld.learndocker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class LearnDockerApplication {

    @GetMapping("/message")
    public String getMessage() {
        return "Welcome to docker";
    }

    public static void main(String[] args) {
        SpringApplication.run(LearnDockerApplication.class, args);
    }

}
