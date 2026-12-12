package stage.ifm.orderservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import stage.ifm.orderservice.RestClients.InventoryRestClient;
import stage.ifm.orderservice.entities.Order;
import stage.ifm.orderservice.entities.OrderState;
import stage.ifm.orderservice.entities.ProductItem;
import stage.ifm.orderservice.model.Product;
import stage.ifm.orderservice.repositories.OrderRepository;
import stage.ifm.orderservice.repositories.ProductItemRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@SpringBootApplication
@EnableFeignClients
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner init(OrderRepository orderRepository, ProductItemRepository  productItemRepository, InventoryRestClient inventoryRestClient) {
        return args -> {
           // List<Product> products = inventoryRestClient.getAllProducts();
            List<String> productsIDs = List.of("P01","P02","P03");
            for (int i=0; i<5; i++) {

                Order order = Order.builder()
                        .id(UUID.randomUUID().toString())
                        .date(LocalDate.now())
                        .orderState(OrderState.PENDING)
                        .build();
                Order savedOrder = orderRepository.save(order);
                productsIDs.forEach(pID->{
                    ProductItem productItem = ProductItem.builder()
                            .ProductId(pID)
                            .quantity(new Random().nextInt(20))
                            .price(Math.random() * 1000)
                            .order(savedOrder)
                            .build();
                    productItemRepository.save(productItem);
                });

            }
        };
    }
}
