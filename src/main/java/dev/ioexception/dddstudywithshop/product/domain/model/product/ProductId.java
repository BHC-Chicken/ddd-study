package dev.ioexception.dddstudywithshop.product.domain.model.product;

import jakarta.persistence.Embeddable;

import java.util.UUID;

@Embeddable
public record ProductId(String value) {
    public ProductId {
        if (value == null) {
            throw new IllegalArgumentException("상품 ID는 null일 수 없습니다.");
        }
    }

    public static ProductId newId() {
        return new ProductId(UUID.randomUUID().toString());
    }
}
