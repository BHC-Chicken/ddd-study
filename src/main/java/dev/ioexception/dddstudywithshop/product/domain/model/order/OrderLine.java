package dev.ioexception.dddstudywithshop.product.domain.model.order;

import dev.ioexception.dddstudywithshop.product.domain.model.product.Price;
import dev.ioexception.dddstudywithshop.product.domain.model.product.ProductId;
import jakarta.persistence.Embeddable;

@Embeddable
public record OrderLine(
        ProductId productId,
        Price price,
        int quantity,
        Amount amount
) {
    public OrderLine(ProductId productId, Price price, int quantity) {
        this(productId, price, quantity, new Amount(price.value() * quantity));
    }
}
