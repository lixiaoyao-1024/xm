package com.zmr.exception;


import com.zmr.common.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 捕获全局的异常
 * 指定controller包
 */
@ControllerAdvice("com.zmr.controller")
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    @ResponseBody  //返回json串
    public Result error(Exception e){
        e.printStackTrace();
        return Result.error(e.getMessage());
    }

    @ExceptionHandler(CustomException.class)
    @ResponseBody  //自定义异常
    public Result error(CustomException e){
//        e.printStackTrace();
        return Result.error(e.getMsg());
    }
}
