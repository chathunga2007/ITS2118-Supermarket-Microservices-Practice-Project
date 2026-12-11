package lk.ijse.orderservice.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lk.ijse.orderservice.client.InventoryClient;
import lk.ijse.orderservice.dto.StockResponse;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final InventoryClient inventoryClient;

    public OrderService(InventoryClient inventoryClient) {
        this.inventoryClient = inventoryClient;
    }

    @CircuitBreaker(name = "inventory", fallbackMethod = "stockFallback")
    public StockResponse checkInventoryStock() {
        return inventoryClient.getStockData();
    }

    public StockResponse stockFallback(Throwable throwable) {
        return new StockResponse(0, false);
    }
}
