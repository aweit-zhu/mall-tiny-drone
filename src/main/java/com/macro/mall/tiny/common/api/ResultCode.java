package com.macro.mall.tiny.common.api;

/**
 * 列舉了一些常用API操作碼
 * Created by macro on 2019/4/19.
 */
public enum ResultCode implements IErrorCode {
    SUCCESS(200, "操作成功"),
    FAILED(500, "操作失敗"),
    VALIDATE_FAILED(404, "引數檢驗失敗"),
    UNAUTHORIZED(401, "暫未登入或token已經過期"),
    FORBIDDEN(403, "沒有相關許可權");
    private long code;
    private String message;

    private ResultCode(long code, String message) {
        this.code = code;
        this.message = message;
    }

    public long getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
