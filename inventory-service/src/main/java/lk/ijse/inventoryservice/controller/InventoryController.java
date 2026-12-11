package lk.ijse.inventoryservice.controller;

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
    public ResponseEntity<String> getStockData() {
        return ResponseEntity.ok(500 + " items in stock");
    }
}
