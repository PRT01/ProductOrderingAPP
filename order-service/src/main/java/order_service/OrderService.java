package order_service;



import com.example.order.client.ProductClient;
import com.example.order.client.UserClient;
import com.example.order.entity.Order;
import com.example.order.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    private final OrderRepository repo;
    private final UserClient userClient;
    private final ProductClient productClient;

    public OrderService(OrderRepository repo, UserClient userClient, ProductClient productClient) {
        this.repo = repo;
        this.userClient = userClient;
        this.productClient = productClient;
    }

    public Order placeOrder(Order order) {

        // Validate user exists
        Object user = userClient.getUser(order.getUserId());

        // Validate product exists
        Object product = productClient.getProduct(order.getProductId());

        return repo.save(order);
    }

    public List<Order> getAll() {
        return repo.findAll();
    }
}
}
