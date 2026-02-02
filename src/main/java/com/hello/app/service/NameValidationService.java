package com.hello.app.service;

import org.springframework.stereotype.Service;

@Service
public class NameValidationService {

    public boolean isValid(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        char firstChar = Character.toLowerCase(name.trim().charAt(0));

        if (firstChar < 'a' || firstChar > 'z') {
            return false;
        }

        return firstChar <= 'm';
    }
}
