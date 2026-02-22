package org.example.sass.pojo.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import org.example.sass.myEnum.AppHttpCodeEnum;

import java.io.Serializable;

/**
 * @author Baolai.Lin
 * @version 1.0
 * @date 2025/5/7
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
public class ResponseResultVO<T> implements Serializable {
    private Integer code;
    private String message;
    private T data;

    public ResponseResultVO() {
        this.code = AppHttpCodeEnum.SUCCESS.getCode();
        this.message =AppHttpCodeEnum.SUCCESS.getMsg();
    }

    public ResponseResultVO(Integer code, T data) {
        this.code = code;
        this.data = data;
    }

    public ResponseResultVO(Integer code, String msg, T data) {
        this.code = code;
        this.message = msg;
        this.data = data;
    }

    public ResponseResultVO(Integer code, String msg) {
        this.code = code;
        this.message = msg;
    }

    public static ResponseResultVO errorResult(int code, String msg) {
        ResponseResultVO result = new ResponseResultVO();
        return result.error(code, msg);
    }

    public static ResponseResultVO okResult() {
        ResponseResultVO result = new ResponseResultVO();
        return result;
    }


    public static ResponseResultVO okResult(int code, String msg) {
        ResponseResultVO result = new ResponseResultVO();
        return result.ok(code, null, msg);
    }

    public static ResponseResultVO okResult(Object data) {
        ResponseResultVO result = setAppHttpCodeEnum(AppHttpCodeEnum.SUCCESS, AppHttpCodeEnum.SUCCESS.getMsg());
        if (data != null) {
            result.setData(data);
        }
        return result;
    }

    public static ResponseResultVO okResult(AppHttpCodeEnum appHttpCodeEnum, Object data) {
        ResponseResultVO result = setAppHttpCodeEnum(appHttpCodeEnum);
        if (data != null) {
            result.setData(data);
        }
        return result;
    }

    public static ResponseResultVO errorResult(AppHttpCodeEnum enums) {
        return setAppHttpCodeEnum(enums, enums.getMsg());
    }

    public static ResponseResultVO errorResult(String msg) {
        return setAppHttpCodeEnum(AppHttpCodeEnum.SYSTEM_ERROR,msg);
    }


    public static ResponseResultVO errorResult(AppHttpCodeEnum enums, String msg) {
        return setAppHttpCodeEnum(enums, msg);
    }

    public static ResponseResultVO setAppHttpCodeEnum(AppHttpCodeEnum enums) {
        return okResult(enums.getCode(), enums.getMsg());
    }

    private static ResponseResultVO setAppHttpCodeEnum(AppHttpCodeEnum enums, String msg) {
        return okResult(enums.getCode(), msg);
    }

    public ResponseResultVO<?> error(Integer code, String msg) {
        this.code = code;
        this.message = msg;
        return this;
    }

    public ResponseResultVO<?> ok(Integer code, T data) {
        this.code = code;
        this.data = data;
        return this;
    }

    public ResponseResultVO<?> ok(Integer code, T data, String msg) {
        this.code = code;
        this.data = data;
        this.message = msg;
        return this;
    }

    public ResponseResultVO<?> ok(T data) {
        this.data = data;
        return this;
    }


}

