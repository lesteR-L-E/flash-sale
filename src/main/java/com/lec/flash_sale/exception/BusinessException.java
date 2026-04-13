package com.lec.flash_sale.exception;

import com.lec.flash_sale.common.ResultCode;

public class BusinessException extends RuntimeException{
    private final Integer code;
    private final String message;

    public BusinessException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.code = resultCode.getCode();
        this.message = resultCode.getMessage();
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
