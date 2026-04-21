package com.grocery.controller;

import com.grocery.model.GroceryItem;
import com.grocery.service.GroceryItemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "*")
public class GroceryItemController {

    @Autowired
    private GroceryItemService service;

    // GET /api/items
    @GetMapping
    public ResponseEntity<List<GroceryItem>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // GET /api/items/1
    @GetMapping("/{id}")
    public ResponseEntity<GroceryItem> getById(@PathVariable Integer id) {
        return service.getById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/items
    @PostMapping
    public ResponseEntity<GroceryItem> create(@Valid @RequestBody GroceryItem item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    // PUT /api/items/1
    @PutMapping("/{id}")
    public ResponseEntity<GroceryItem> update(
            @PathVariable Integer id,
            @Valid @RequestBody GroceryItem item) {
        return ResponseEntity.ok(service.update(id, item));
    }

    // DELETE /api/items/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // GET /api/items/search?q=milk
    @GetMapping("/search")
    public ResponseEntity<List<GroceryItem>> search(@RequestParam String q) {
        return ResponseEntity.ok(service.search(q));
    }

    // GET /api/items/category/Dairy
    @GetMapping("/category/{name}")
    public ResponseEntity<List<GroceryItem>> byCategory(@PathVariable String name) {
        return ResponseEntity.ok(service.getByCategory(name));
    }

    // GET /api/items/alerts/low-stock
    @GetMapping("/alerts/low-stock")
    public ResponseEntity<List<GroceryItem>> lowStock() {
        return ResponseEntity.ok(service.getLowStock());
    }

    // GET /api/items/alerts/out-of-stock
    @GetMapping("/alerts/out-of-stock")
    public ResponseEntity<List<GroceryItem>> outOfStock() {
        return ResponseEntity.ok(service.getOutOfStock());
    }

    // GET /api/items/alerts/expiring?days=7
    @GetMapping("/alerts/expiring")
    public ResponseEntity<List<GroceryItem>> expiringSoon(
            @RequestParam(defaultValue = "7") int days) {
        return ResponseEntity.ok(service.getExpiringSoon(days));
    }

    // PATCH /api/items/1/stock   body: { "change": -5.0 }
    @PatchMapping("/{id}/stock")
    public ResponseEntity<GroceryItem> adjustStock(
            @PathVariable Integer id,
            @RequestBody Map<String, Double> body) {
        return ResponseEntity.ok(service.adjustStock(id, body.get("change")));
    }

    // GET /api/items/summary
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Long>> summary() {
        return ResponseEntity.ok(service.getSummary());
    }
}
