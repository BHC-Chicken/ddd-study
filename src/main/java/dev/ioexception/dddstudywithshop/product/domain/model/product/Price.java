package dev.ioexception.dddstudywithshop.product.domain.model.product;

import jakarta.persistence.Embeddable;

@Embeddable
public record Price(int value) {
    public Price {
        if (value < 1) {
            throw new IllegalArgumentException("가격은 1원 이상이어야 합니다.");
        }
    }

    public boolean isGreaterThan(Price other) {
        return this.value > other.value;
    }
}