package com.photography.platform.dto;

public class ResponseDTO<T> {

    private boolean success;
    private String message;
    private T data;
    private String error;

    public static <T> ResponseDTO<T> success(T data, String message) {
        ResponseDTO<T> response = new ResponseDTO<>();
        response.setSuccess(true);
        response.setMessage(message);
        response.setData(data);
        return response;
    }

    public static <T> ResponseDTO<T> success(T data) {
        return success(data, "操作成功");
    }

    public static <T> ResponseDTO<T> error(String error) {
        ResponseDTO<T> response = new ResponseDTO<>();
        response.setSuccess(false);
        response.setError(error);
        return response;
    }
    
    // 显式的getter/setter方法
    public boolean isSuccess() {
        return success;
    }
    
    public void setSuccess(boolean success) {
        this.success = success;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public T getData() {
        return data;
    }
    
    public void setData(T data) {
        this.data = data;
    }
    
    public String getError() {
        return error;
    }
    
    public void setError(String error) {
        this.error = error;
    }
}