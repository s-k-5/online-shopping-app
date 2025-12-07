package com.sk.microservices.inventory.exception.custom;

import com.sk.microservices.inventory.exception.BaseException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;

@Slf4j
public class ResourceNotFoundException extends BaseException {

    public ResourceNotFoundException(String message) {
        super(message, "RESOURCE_NOT_FOUND", HttpStatus.NOT_FOUND);
        log.warn("[ResourceNotFoundException] {}", message);
    }
}
