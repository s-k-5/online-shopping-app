package com.sk.order_service.exception.custom;

import com.sk.order_service.exception.BaseException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;

@Slf4j
public class DataConflictException extends BaseException {

    public DataConflictException(String message) {
        super(message, "DATA_CONFLICT", HttpStatus.CONFLICT);
        log.warn("[DataConflictExceptionException] {}", message);
    }
}
