package stage.ifm.inventoryservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @Builder @ToString
public class Product {
      @Id
    private String id;
    private String name;
    private Double price;
    private Integer quantity;
}
