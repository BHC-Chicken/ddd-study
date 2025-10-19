package dev.ioexception.dddstudywithshop.product.domain.model.product;

import jakarta.persistence.Embeddable;

@Embeddable
public record ProductName(String value) {
    public ProductName {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("상품 이름은 한 글자 이상이어야 합니다.");
        }
    }
}
