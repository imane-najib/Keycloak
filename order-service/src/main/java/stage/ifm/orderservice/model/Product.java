package stage.ifm.orderservice.model;

import lombok.*;


@NoArgsConstructor @AllArgsConstructor @Data @Builder @ToString
public class Product {
    private String id;
    private String name;
    private Double price;
    private Integer quantity;
}
