package dev.ioexception.dddstudywithshop.product.domain.model.product;

import jakarta.persistence.Embeddable;

@Embeddable
public record SoldOut(boolean value) {

    public static SoldOut fromStock(Stock stock) {

        return new SoldOut(stock.isOutOfStock());
    }
}
