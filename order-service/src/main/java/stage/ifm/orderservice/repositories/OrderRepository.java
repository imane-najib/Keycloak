package stage.ifm.orderservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import stage.ifm.orderservice.entities.Order;

public interface OrderRepository extends JpaRepository<Order, String> {
}
