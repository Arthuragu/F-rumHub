package com.example.backend_forum.shared.exceptions.user;

import com.example.backend_forum.shared.exceptions.ApiException;
import org.springframework.http.HttpStatus;

public class EmailAlreadyInUseException extends ApiException {

    public EmailAlreadyInUseException() {
        super(
                "Email already in use",
                HttpStatus.BAD_REQUEST,
                "EMAIL_ALREADY_IN_USE"
        );
    }
}