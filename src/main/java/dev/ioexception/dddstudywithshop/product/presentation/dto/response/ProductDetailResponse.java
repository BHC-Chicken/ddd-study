package dev.ioexception.dddstudywithshop.product.presentation.dto.response;

import dev.ioexception.dddstudywithshop.product.domain.model.product.Product;

public record ProductDetailResponse(
        String productId,
        String productName,
        int price,
        int stock,
        boolean soldOut
) {
    public static ProductDetailResponse from(Product product) {
        return new ProductDetailResponse(
                product.getProductId().value(),
                product.getName().value(),
                product.getPrice().value(),
                product.getStock().quantity(),
                product.isSoldOut()
        );
    }
}

