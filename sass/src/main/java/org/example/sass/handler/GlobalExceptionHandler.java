package org.example.sass.handler;


import lombok.extern.slf4j.Slf4j;
import org.example.sass.handler.Exception.SystemException;
import org.example.sass.myEnum.AppHttpCodeEnum;
import org.example.sass.pojo.base.ResponseResultVO;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author Baolai.Lin
 * @version 1.0
 * @date 2024/3/10
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    //捕获的自定义异常
    @ExceptionHandler({SystemException.class, RuntimeException.class})
    public ResponseResultVO systemExceptionHandler(Exception e) {
        //打印异常
        log.error("出现了异常!{}", e);
        //从异常信息中获取提示异常信息封装返回
        if (e instanceof SystemException) {
            SystemException systemException = (SystemException) e;
            return ResponseResultVO.errorResult(systemException.getCode(), systemException.getMsg());
        } else {
            return ResponseResultVO.errorResult(AppHttpCodeEnum.SYSTEM_ERROR.getCode(), e.getMessage());
        }
    }

    @ExceptionHandler(Exception.class)
    public ResponseResultVO exceptionHandler(Exception e) {
        //打印异常
        log.error("出现了异常!{}", e.getMessage());
        //从异常信息中获取提示异常信息封装返回
        return ResponseResultVO.errorResult(AppHttpCodeEnum.SYSTEM_ERROR.getCode(), e.getMessage());
    }
}
