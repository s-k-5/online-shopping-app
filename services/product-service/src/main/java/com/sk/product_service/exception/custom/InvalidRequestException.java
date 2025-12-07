package com.sk.product_service.exception.custom;

import com.sk.product_service.exception.BaseException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;

@Slf4j
public class InvalidRequestException extends BaseException {

    public InvalidRequestException(String message) {
        super(message, "INVALID_REQUEST", HttpStatus.BAD_REQUEST);
        log.warn("[InvalidRequestException] {}", message);
    }

}
