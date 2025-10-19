package dev.ioexception.dddstudywithshop.product.domain.repository;

import dev.ioexception.dddstudywithshop.product.domain.model.order.Order;
import dev.ioexception.dddstudywithshop.product.domain.model.order.OrderId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, OrderId> {
}
