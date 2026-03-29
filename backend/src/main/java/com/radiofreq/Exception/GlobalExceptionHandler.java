package com.radiofreq.Exception;

import com.radiofreq.common.Result;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/*
 * 全局异常处理器
 * */
@RestControllerAdvice
@Slf4j
@Hidden //与swagger有关
public class GlobalExceptionHandler {

    /*
     * 统一异常处理方法
     * */
    @ExceptionHandler
    public Result handleException(BaseException e) {
        log.error(e.getMessage());
        return Result.error(e.getMessage());
    }

}
