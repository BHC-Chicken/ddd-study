package dev.ioexception.dddstudywithshop.product.domain.service;

import dev.ioexception.dddstudywithshop.product.domain.model.order.Order;
import dev.ioexception.dddstudywithshop.product.domain.model.order.OrderLine;
import dev.ioexception.dddstudywithshop.product.domain.model.order.Orderer;
import dev.ioexception.dddstudywithshop.product.domain.model.product.Product;
import dev.ioexception.dddstudywithshop.product.presentation.dto.request.OrderRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderPlacementService {

    public Order placeOrder(Orderer orderer, List<Product> products, List<OrderRequest.ProductOrder> productOrders) {
        List<OrderLine> orderLines = createOrderLines(products, productOrders);
        decreaseStock(products, productOrders);

        return new Order(orderer, orderLines);
    }

    private List<OrderLine> createOrderLines(List<Product> products, List<OrderRequest.ProductOrder> productOrders) {
        return products.stream().map(product -> {
            int quantity = productOrders.stream()
                    .filter(po -> po.productId().equals(product.getProductId().value()))
                    .findFirst()
                    .orElseThrow()
                    .quantity();

            return new OrderLine(product.getProductId(), product.getPrice(), quantity);
        }).toList();
    }

    private void decreaseStock(List<Product> products, List<OrderRequest.ProductOrder> productOrders) {
        products.forEach(product -> {
            int quantity = productOrders.stream()
                    .filter(po -> po.productId().equals(product.getProductId().value()))
                    .findFirst()
                    .orElseThrow()
                    .quantity();

            product.changeStock(product.getStock().decrease(quantity));
        });
    }
}
