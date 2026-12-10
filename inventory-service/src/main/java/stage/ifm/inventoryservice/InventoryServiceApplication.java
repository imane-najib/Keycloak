package stage.ifm.inventoryservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import stage.ifm.inventoryservice.entities.Product;
import stage.ifm.inventoryservice.repository.ProductRepository;

import java.util.UUID;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner init(ProductRepository productRepository) {
        return args -> {
            productRepository.save(
                    Product.builder()
                            .id(UUID.randomUUID().toString())
                            .name("Computer")
                            .price(2300.)
                            .quantity(12)
                            .build());
            productRepository.save(
                    Product.builder()
                            .id(UUID.randomUUID().toString())
                            .name("Printer")
                            .price(1200.)
                            .quantity(10)
                            .build());
            productRepository.save(
                    Product.builder()
                            .id(UUID.randomUUID().toString())
                            .name("Smart Phone")
                            .price(4200.)
                            .quantity(34)
                            .build());


        };
    }

}
