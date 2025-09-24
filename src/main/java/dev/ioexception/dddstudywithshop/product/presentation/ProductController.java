package dev.ioexception.dddstudywithshop.product.presentation;

import dev.ioexception.dddstudywithshop.product.application.ProductService;
import dev.ioexception.dddstudywithshop.product.presentation.dto.response.ProductListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<ProductListResponse> getProductList(@RequestParam(defaultValue = "1") int page) {

        return ResponseEntity.ok(productService.getProductList(page));
    }
}
