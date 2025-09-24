package dev.ioexception.dddstudywithshop.product.presentation.dto.request;

import dev.ioexception.dddstudywithshop.product.domain.model.Price;
import dev.ioexception.dddstudywithshop.product.domain.model.ProductName;
import dev.ioexception.dddstudywithshop.product.domain.model.Stock;

public record ProductCreateRequest(ProductName productName, Price price, Stock stock) {
}
