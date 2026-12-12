package stage.ifm.orderservice.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import stage.ifm.orderservice.RestClients.InventoryRestClient;
import stage.ifm.orderservice.entities.Order;
import stage.ifm.orderservice.repositories.OrderRepository;

import java.util.List;

@RestController
@RequestMapping("/api")
public class OrdersRestControllers {
    private  OrderRepository orderRepository;
    private  InventoryRestClient inventoryRestClient;

    public OrdersRestControllers(OrderRepository orderRepository, InventoryRestClient inventoryRestClient) {
        this.orderRepository = orderRepository;
        this.inventoryRestClient = inventoryRestClient;
    }

    @GetMapping("/orders")
    public List<Order> findAllOrders(){
        List<Order> orders = orderRepository.findAll();
        orders.forEach(order -> {
            order.getProductItems().forEach(pi -> {
                pi.setProduct(inventoryRestClient.findProductById(pi.getProductId()));
            });
        });
        return orders;
    }

    @GetMapping("/orders/{id}")
    public Order findAllOrders(@PathVariable String id){
        Order order= orderRepository.findById(id).get();
        order.getProductItems().forEach(pi->{
            pi.setProduct(inventoryRestClient.findProductById(pi.getProductId()));
        });
        return order;
    }
}
