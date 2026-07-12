package com.insightforge.common;

//用来封装返回给前端的响应数据
public class Result<T> {//T是泛型，表示返回数据的类型，可以是任意类型
    private Integer code;//状态码，200表示成功，其他表示失败
    private String message;//提示信息，成功时为"success"，失败时为具体的错误信息
    private T data;//返回的数据，成功时为具体的数据，失败时为null

    private Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> Result<T> success(T data) {
        return new Result<>(200, "success", data);
    }

    public static <T> Result<T> fail(Integer code, String message) {
        return new Result<>(code, message, null);
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }
}
