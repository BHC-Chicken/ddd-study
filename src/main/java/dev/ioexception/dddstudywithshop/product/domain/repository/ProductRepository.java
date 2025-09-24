package dev.ioexception.dddstudywithshop.product.domain.repository;

import dev.ioexception.dddstudywithshop.product.domain.model.Product;
import dev.ioexception.dddstudywithshop.product.domain.model.ProductId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, ProductId> {
}
