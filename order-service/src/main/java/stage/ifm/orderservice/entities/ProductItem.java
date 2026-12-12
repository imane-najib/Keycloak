package stage.ifm.orderservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Entity
@NoArgsConstructor
@Data
@AllArgsConstructor
@Builder
@ToString
public class ProductItem {
    @Id
    private Long Id;
    private String ProductId;
    private Double price;
    private Integer quantity;
    @ManyToOne
    private Order order;
}
