package com.raudha.ads_kasir.models;

import java.util.List;

public class TransactionResponse {
    private boolean success;
    private String message;
    private List<Transaction> data;
    private int total;
    private int page;
    private int totalPages;

    public TransactionResponse() {}

    public TransactionResponse(boolean success, String message, List<Transaction> data, int total, int page, int totalPages) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.total = total;
        this.page = page;
        this.totalPages = totalPages;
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

    public List<Transaction> getData() {
        return data;
    }

    public void setData(List<Transaction> data) {
        this.data = data;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }
}