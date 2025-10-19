package dev.ioexception.dddstudywithshop.product.domain.model.order;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Order {

    @EmbeddedId
    private OrderId orderId;

    @Embedded
    private Orderer orderer; // 주문자 정보 (Value Object)

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "order_line", joinColumns = @JoinColumn(name = "order_id"))
    @OrderColumn(name = "line_idx")
    private List<OrderLine> orderLines;

    @Embedded
    private Amount amount; // 총 주문 금액 (Value Object)

    @Enumerated(EnumType.STRING)
    private OrderStatus status; // 주문 상태 (ENUM)

    private LocalDateTime orderDate;

    // 생성자에서 핵심 로직을 처리합니다.
    public Order(Orderer orderer, List<OrderLine> orderLines) {
        this.orderId = OrderId.newId();
        this.orderer = orderer;
        this.orderLines = orderLines;
        this.amount = calculateTotalAmounts();
        this.status = OrderStatus.PAYMENT_WAITING;
        this.orderDate = LocalDateTime.now();
    }

    private Amount calculateTotalAmounts() {
        int total = this.orderLines.stream()
                .mapToInt(ol -> ol.amount().value())
                .sum();
        return new Amount(total);
    }
}
