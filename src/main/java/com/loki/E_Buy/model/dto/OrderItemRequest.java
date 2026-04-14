package com.loki.E_Buy.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}
