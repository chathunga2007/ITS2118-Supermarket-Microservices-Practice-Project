package lk.ijse.orderservice.client;

import lk.ijse.orderservice.dto.StockResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "inventory-service", url = "http://localhost:8081/api/inventory")
public interface InventoryClient {
    @GetMapping("/api/inventory/stock")
    StockResponse getStockData();
}
