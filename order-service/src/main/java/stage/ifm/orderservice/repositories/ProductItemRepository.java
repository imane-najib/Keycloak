package stage.ifm.orderservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import stage.ifm.orderservice.entities.ProductItem;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
}
