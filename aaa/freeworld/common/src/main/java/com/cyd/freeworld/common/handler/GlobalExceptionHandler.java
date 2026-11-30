package com.cyd.freeworld.common.handler;

import com.cyd.freeworld.common.exception.ServiceException;
import com.cyd.freeworld.common.result.GeneralResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ServiceException.class)
    public GeneralResult serviceExceptionHandler(ServiceException ex){
        return GeneralResult.error(ex.getCode() != null ? Integer.parseInt(ex.getCode()) : 40200, ex.getMessage());
    }
}
