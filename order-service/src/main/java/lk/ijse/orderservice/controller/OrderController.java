package lk.ijse.orderservice.controller;

import lk.ijse.orderservice.dto.StockResponse;
import lk.ijse.orderservice.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<String> getStatus() {
        return ResponseEntity.ok("Inventory Service is running");
    }

    @GetMapping("/stock")
    public ResponseEntity<StockResponse> getInventoryStock() {
        return ResponseEntity.ok(orderService.checkInventoryStock());
    }
}
