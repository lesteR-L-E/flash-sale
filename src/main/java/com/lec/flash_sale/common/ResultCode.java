package com.lec.flash_sale.common;


public enum ResultCode {

    SUCCESS(200, "success"),

    PARAM_ERROR(400, "参数错误"),

    UNAUTHORIZED(401, "未登录"),

    FORBIDDEN(403, "无权限"),

    SYSTEM_ERROR(500, "系统错误"),

    USER_NOT_EXIST(1001, "用户不存在"),
    PASSWORD_ERROR(1002, "密码错误"),
    LOGIN_TYPE_NOT_SELECTED(1003, "请选择登录方式"),
    STOCK_EMPTY(1005,"没库存"),
    USER_HIGH_RISK(1004,"账号存在风险，已被限制"),
    DUPLICATE_ORDER(1006,"重复下单"),
    SECKILL_PRICE_HIGHER_THAN_ORIGINAL(1007,"秒杀价格高于原价"),
    START_TIME_AFTER_END_TIME(1008,"开始时间晚于结束时间"),
    STOCK_DEDUCTION_FAILED(1009,"库存扣减失败"),
    REGISTER_TYPE_NOT_SELECTED(1010,"请选择注册方式"),
    SEND_CODE_TOO_FREQUENTLY(1011,"发送过于频繁，请稍后再试"),
    CODE_ERROR(1012,"验证码错误"),
    CODE_OUTDATE(1013,"验证码已过期"),
    CODE_EMPTY(1014,"验证码为空"),
    ORDER_NOT_EXIST(1015,"不存在此商品"),
    ORDER_STATUS_ERROR(1016,"订单状态异常");


    private final Integer code;
    private final String message;

    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}