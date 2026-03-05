package com.example.backend_forum.shared.exceptions.user;

import com.example.backend_forum.shared.exceptions.ApiException;
import org.springframework.http.HttpStatus;

public class UserNotFoundException extends ApiException {

    public UserNotFoundException() {
        super(
                "User not found",
                HttpStatus.NOT_FOUND,
                "USER_NOT_FOUND"
        );
    }
}