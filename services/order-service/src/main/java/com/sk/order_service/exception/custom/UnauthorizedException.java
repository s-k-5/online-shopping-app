package com.sk.order_service.exception.custom;

import com.sk.order_service.exception.BaseException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;

@Slf4j
public class UnauthorizedException extends BaseException {

    public UnauthorizedException(String message) {
        super(message, "UNAUTHORIZED_ACCESS", HttpStatus.UNAUTHORIZED);
        log.warn("[UnauthorizedException] {}", message);
    }
}
