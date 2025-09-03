package com.common.model;

public class Response {
    private int status;
    private String error;
    private String code;
    private String message;

    public Response(BodyData bodyData, BodyDataHttp httpData) {
        this.code = bodyData.code();
        this.message = bodyData.message();
        this.status = httpData.status();
        this.error = httpData.error();
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    @Override
    public String toString() {
        return "Response{" +
                "status=" + status +
                ", error='" + error + '\'' +
                ", code='" + code + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
