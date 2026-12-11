package lk.ijse.inventoryservice.controller;

import lk.ijse.inventoryservice.dto.StockResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    @GetMapping
    public ResponseEntity<String> getStatus() {
        return ResponseEntity.ok("Inventory Service is running");
    }

    @GetMapping("/stock")
    public ResponseEntity<StockResponse> getStockData() {
        return ResponseEntity.ok(new StockResponse(50, true));
    }
}
