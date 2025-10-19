package dev.ioexception.dddstudywithshop.product.application;

import dev.ioexception.dddstudywithshop.product.domain.model.product.Price;
import dev.ioexception.dddstudywithshop.product.domain.model.product.Product;
import dev.ioexception.dddstudywithshop.product.domain.model.product.ProductName;
import dev.ioexception.dddstudywithshop.product.domain.model.product.Stock;
import dev.ioexception.dddstudywithshop.product.domain.repository.ProductRepository;
import dev.ioexception.dddstudywithshop.product.presentation.dto.request.ProductCreateRequest;
import dev.ioexception.dddstudywithshop.product.presentation.dto.response.ProductDetailResponse;
import dev.ioexception.dddstudywithshop.product.presentation.dto.response.ProductListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final int PAGE_SIZE = 10;
    private final ProductRepository productRepository;

    public ProductDetailResponse registerProduct(ProductCreateRequest productCreateRequest) {
        Product product = new Product(
                new ProductName(productCreateRequest.productName()),
                new Price(productCreateRequest.price()),
                new Stock(productCreateRequest.stock())
        );

        Product savedProduct = productRepository.save(product);

        return new ProductDetailResponse(savedProduct.getProductId().value(), savedProduct.getName().value(), savedProduct.getPrice().value(), savedProduct.getStock().quantity(), savedProduct.getSoldOut().value());
    }

    @Transactional(readOnly = true)
    public ProductListResponse getProductList(int page) {
        Pageable pageable = PageRequest.of(page - 1, PAGE_SIZE);
        Page<Product> productList = productRepository.findAll(pageable);

        List<ProductDetailResponse> productResponses = productList.stream()
                .map(ProductDetailResponse::from)
                .toList();

        return new ProductListResponse(
                productResponses,
                productList.getTotalPages(),
                productList.getNumber() + 1
        );
    }
}
