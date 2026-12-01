package com.demo.user.model;

import java.util.List;

// MODEL - CONSUMER copy of order-service's contract (intentionally NOT shared).
public record OrderDto(Long id, Long buyerId, List<OrderItemDto> items, OrderStatus status, PaymentMethod paymentMethod, ShippingAddressDto shippingAddress, double totalAmount, String currency, long placedAt, long updatedAt, String notes) {}
