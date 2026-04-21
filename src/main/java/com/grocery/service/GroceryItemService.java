package com.grocery.service;

import com.grocery.model.GroceryItem;
import com.grocery.repository.GroceryItemRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class GroceryItemService {

    @Autowired
    private GroceryItemRepository repo;

    // ── CRUD ──────────────────────────────────────────────

    public List<GroceryItem> getAll() {
        return repo.findAll();
    }

    public Optional<GroceryItem> getById(Integer id) {
        return repo.findById(id);
    }

    @Transactional
    public GroceryItem create(GroceryItem item) {
        return repo.save(item);
    }

    @Transactional
    public GroceryItem update(Integer id, GroceryItem updated) {
        GroceryItem existing = repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Item not found with id: " + id));

        existing.setName(updated.getName());
        existing.setCategory(updated.getCategory());
        existing.setSupplier(updated.getSupplier());
        existing.setQuantity(updated.getQuantity());
        existing.setUnit(updated.getUnit());
        existing.setPricePerUnit(updated.getPricePerUnit());
        existing.setMinStockLevel(updated.getMinStockLevel());
        existing.setImageUrl(updated.getImageUrl());
        existing.setExpiryDate(updated.getExpiryDate());

        return repo.save(existing);
    }

    @Transactional
    public void delete(Integer id) {
        repo.deleteById(id);
    }

    // ── Stock ──────────────────────────────────────────────

    @Transactional
    public GroceryItem adjustStock(Integer id, Double change) {
        GroceryItem item = repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Item not found with id: " + id));

        double newQty = item.getQuantity() + change;
        if (newQty < 0)
            throw new IllegalArgumentException("Insufficient stock for: " + item.getName());

        item.setQuantity(newQty);
        return repo.save(item);
    }

    // ── Search & Filter ───────────────────────────────────

    public List<GroceryItem> search(String query) {
        return repo.search(query);
    }

    public List<GroceryItem> getByCategory(String category) {
        return repo.findByCategory_Name(category);
    }

    public List<GroceryItem> getLowStock() {
        return repo.findLowStockItems();
    }

    public List<GroceryItem> getOutOfStock() {
        return repo.findOutOfStockItems();
    }

    public List<GroceryItem> getExpiringSoon(int days) {
        return repo.findExpiringSoon(days);
    }

    // ── Summary ────────────────────────────────────────────

    public Map<String, Long> getSummary() {
        return Map.of(
            "total",      repo.count(),
            "lowStock",   (long) repo.findLowStockItems().size(),
            "outOfStock", (long) repo.findOutOfStockItems().size(),
            "inStock",    repo.count() - repo.findLowStockItems().size()
        );
    }
}
