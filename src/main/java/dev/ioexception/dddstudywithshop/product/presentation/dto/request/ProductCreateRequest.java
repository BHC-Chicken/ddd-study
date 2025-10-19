package dev.ioexception.dddstudywithshop.product.presentation.dto.request;

public record ProductCreateRequest(String productName, int price, int stock) {
}
