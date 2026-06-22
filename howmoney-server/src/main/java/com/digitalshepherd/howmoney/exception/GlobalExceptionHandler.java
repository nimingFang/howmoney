package com.digitalshepherd.howmoney.exception;

import com.digitalshepherd.howmoney.common.Result;
import com.digitalshepherd.howmoney.common.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

/**
 * 全局异常处理器，拦截所有 Controller 层抛出的异常，
 * 统一包装为 {@link Result} 返回给前端。
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 捕获 DTO 校验失败异常（@Valid 触发）
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<?> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("; "));
        log.warn("参数校验失败: {}", message);
        return Result.fail(ResultCode.BAD_REQUEST.getCode(), message);
    }

    /**
     * 捕获业务逻辑中主动抛出的非法参数异常
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public Result<?> handleIllegalArgument(IllegalArgumentException ex) {
        log.warn("业务参数异常: {}", ex.getMessage());
        return Result.fail(ResultCode.BAD_REQUEST.getCode(), ex.getMessage());
    }

    /**
     * 兜底捕获所有未处理的异常
     */
    @ExceptionHandler(Exception.class)
    public Result<?> handleException(Exception ex) {
        log.error("系统内部异常", ex);
        return Result.fail(ResultCode.INTERNAL_ERROR);
    }
}
