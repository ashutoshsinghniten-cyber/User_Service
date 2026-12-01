package com.demo.user.model;

public record OrderItemDto(Long itemId, String itemName, int quantity, double unitPrice) {}
