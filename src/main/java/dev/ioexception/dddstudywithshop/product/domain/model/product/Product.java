package dev.ioexception.dddstudywithshop.product.domain.model.product;

import jakarta.persistence.Embedded;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product {

    @EmbeddedId
    private ProductId productId;

    @Embedded
    private ProductName name;

    @Embedded
    private Price price;

    @Embedded
    private Stock stock;

    @Embedded
    private SoldOut soldOut;

    public Product(ProductName name, Price price, Stock stock) {
        this.productId = ProductId.newId();
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.soldOut = SoldOut.fromStock(stock);
    }

    public void changeStock(Stock newStock) {
        this.stock = newStock;
        this.soldOut = SoldOut.fromStock(newStock);
    }

    public boolean isSoldOut() {
        return soldOut.value();
    }
}
