package com.thought_sync.Account.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ResourceAlreadyExistException extends RuntimeException {
    public ResourceAlreadyExistException(String entity, String field, String value)  {
        super(String.format("%s is already exist with the given input %s: %s", entity, field, value));
    }
}
