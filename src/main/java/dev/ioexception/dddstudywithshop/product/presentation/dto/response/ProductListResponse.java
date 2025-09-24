package dev.ioexception.dddstudywithshop.product.presentation.dto.response;

import java.util.List;

public record ProductListResponse(List<ProductDetailResponse> productList, int totalPage, int number) {
}
