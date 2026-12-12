package stage.ifm.orderservice.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import stage.ifm.orderservice.model.Product;

@Entity
@NoArgsConstructor
@Data
@AllArgsConstructor
@Builder
@ToString
public class ProductItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String ProductId;
    private Double price;
    private Integer quantity;
    @ManyToOne
    @JsonIgnore
    private Order order;

    @Transient
    private Product product;
}
