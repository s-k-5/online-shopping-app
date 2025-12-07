package com.sk.microservices.inventory.exception.custom;

import com.sk.microservices.inventory.exception.BaseException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;

@Slf4j
public class BusinessValidationException extends BaseException {

    public BusinessValidationException(String message) {
        super(message, "BUSINESS_RULE_FAILED", HttpStatus.BAD_REQUEST);
        log.warn("[BusinessValidationException] {}", message);
    }
}
