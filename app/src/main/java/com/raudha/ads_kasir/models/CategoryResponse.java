package com.raudha.ads_kasir.models;

import java.util.List;

public class CategoryResponse {
    private boolean success;
    private String message;
    private List<Category> data;

    public CategoryResponse() {}

    public CategoryResponse(boolean success, String message, List<Category> data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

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

    public List<Category> getData() {
        return data;
    }

    public void setData(List<Category> data) {
        this.data = data;
    }
}