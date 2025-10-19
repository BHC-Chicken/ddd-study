package dev.ioexception.dddstudywithshop.product.presentation.dto.request;

import java.util.List;

public record OrderRequest(List<ProductOrder> productOrders) {
    public record ProductOrder(String productId, int quantity) {
    }
}