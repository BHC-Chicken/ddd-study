package dev.ioexception.dddstudywithshop.product.application;

import dev.ioexception.dddstudywithshop.product.domain.model.order.Order;
import dev.ioexception.dddstudywithshop.product.domain.model.order.Orderer;
import dev.ioexception.dddstudywithshop.product.domain.model.product.Product;
import dev.ioexception.dddstudywithshop.product.domain.model.product.ProductId;
import dev.ioexception.dddstudywithshop.product.domain.repository.OrderRepository;
import dev.ioexception.dddstudywithshop.product.domain.repository.ProductRepository;
import dev.ioexception.dddstudywithshop.product.domain.service.OrderPlacementService;
import dev.ioexception.dddstudywithshop.product.presentation.dto.request.OrderRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final OrderPlacementService orderPlacementService;

    @Transactional
    public String createOrder(Orderer orderer, OrderRequest orderRequest) {
        List<ProductId> productIds = orderRequest.productOrders().stream()
                .map(productOrder -> new ProductId(productOrder.productId()))
                .toList();

        List<Product> products = productRepository.findAllById(productIds);

        if (productIds.size() != products.size()) {
            throw new IllegalArgumentException("존재하지 않는 상품이 포함되어 있습니다.");
        }

        Order newOrder = orderPlacementService.placeOrder(orderer, products, orderRequest.productOrders());
        orderRepository.save(newOrder);

        return newOrder.getOrderId().value();
    }
}
