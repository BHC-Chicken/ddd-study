package dev.ioexception.dddstudywithshop.product.domain.model.order;

import jakarta.persistence.Embeddable;

import java.util.UUID;

@Embeddable
public record OrderId(String value) {
    public OrderId {
        if (value == null) {
            throw new IllegalArgumentException("주문 ID는 null일 수 없습니다.");
        }
    }

    public static OrderId newId() {
        return new OrderId(UUID.randomUUID().toString());
    }
}