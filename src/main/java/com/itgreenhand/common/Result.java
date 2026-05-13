package com.itgreenhand.common;

import lombok.Data;

@Data
public class Result<T> {
    private Integer code;    // 状态码：200 成功，500 失败
    private String msg;      // 提示信息
    private T data;          // 返回的数据主体

    // 快捷返回成功的方法
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("操作成功");
        result.setData(data);
        return result;
    }

    // 快捷返回失败的方法
    public static <T> Result<T> error(String msg) {
        Result<T> result = new Result<>();
        result.setCode(500);
        result.setMsg(msg);
        return result;
    }
}