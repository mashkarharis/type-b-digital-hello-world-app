package com.hello.app.controller;

import com.hello.app.dto.ErrorResponse;
import com.hello.app.dto.HelloResponse;
import com.hello.app.service.NameValidationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

    private final NameValidationService nameValidationService;

    public HelloWorldController(NameValidationService nameValidationService) {
        this.nameValidationService = nameValidationService;
    }

    @GetMapping("/hello-world")
    public ResponseEntity<?> helloWorld(
            @RequestParam(required = false) String name) {

        if (!nameValidationService.isValid(name)) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse("Invalid Input"));
        }

        return ResponseEntity.ok(
                new HelloResponse("Hello " + name.trim())
        );
    }
}

