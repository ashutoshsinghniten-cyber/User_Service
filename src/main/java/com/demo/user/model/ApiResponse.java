package com.demo.user.model;

public record ApiResponse<T>(T data, String status, String message, long timestamp, int totalCount) {}
