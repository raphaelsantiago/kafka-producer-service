package com.example.producer.dto;

public class MessageResponse {

    private String status;
    private String detail;

    public MessageResponse() {
    }

    public MessageResponse(String status, String detail) {
        this.status = status;
        this.detail = detail;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }
}

