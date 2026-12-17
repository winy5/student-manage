package com.example.studentmanage.common;

import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 * 将参数校验失败的异常统一转换为 Result 格式返回
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理 @RequestBody 参数校验异常
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<String> handleMethodArgumentNotValid(MethodArgumentNotValidException e) {
        return buildError(e.getBindingResult().getFieldError());
    }

    /**
     * 处理表单绑定参数校验异常（兼容 GET/POST 表单）
     */
    @ExceptionHandler(BindException.class)
    public Result<String> handleBindException(BindException e) {
        return buildError(e.getBindingResult().getFieldError());
    }

    private Result<String> buildError(FieldError fieldError) {
        String msg = fieldError == null ? "参数校验失败" : fieldError.getDefaultMessage();
        return Result.error(400, msg);
    }
}