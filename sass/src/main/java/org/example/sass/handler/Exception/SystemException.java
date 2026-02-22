package org.example.sass.handler.Exception;


import org.example.sass.myEnum.AppHttpCodeEnum;

/**
 * @author Baolai.Lin
 * @version 1.0
 * @date 2024/3/10
 */
public class SystemException extends RuntimeException {
    private int code;

    private final String msg;

    public SystemException(AppHttpCodeEnum httpCodeEnum) {
        super(httpCodeEnum.getMsg());
        this.code = httpCodeEnum.getCode();
        this.msg = httpCodeEnum.getMsg();
    }

    public SystemException(String message) {
        super(message);
        this.msg = message;
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
