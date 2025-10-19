package dev.ioexception.dddstudywithshop.product.domain.model.order;

import jakarta.persistence.Embeddable;

@Embeddable
public record Orderer(String memberId, String name) {}