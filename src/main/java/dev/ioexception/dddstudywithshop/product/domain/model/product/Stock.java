package dev.ioexception.dddstudywithshop.product.domain.model.product;

import jakarta.persistence.Embeddable;

@Embeddable
public record Stock(int quantity) {
    public Stock {
        if (quantity < 0) {
            throw new IllegalArgumentException("재고는 0개 이상이어야 합니다.");
        }
    }

    public boolean isOutOfStock() {

        return quantity == 0;
    }

    public Stock decrease(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("감소 수량은 1개 이상이어야 합니다.");
        }

        if (quantity - amount < 0) {
            throw new IllegalStateException("재고가 부족합니다.");
        }

        return new Stock(quantity - amount);
    }

    public Stock increase(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("증가 수량은 1개 이상이어야 합니다.");
        }

        return new Stock(quantity + amount);
    }
}
