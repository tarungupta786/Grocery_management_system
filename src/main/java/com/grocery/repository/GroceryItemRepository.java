package com.grocery.repository;

import com.grocery.model.GroceryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroceryItemRepository extends JpaRepository<GroceryItem, Integer> {

    // Search by name containing keyword (case-insensitive)
    List<GroceryItem> findByNameContainingIgnoreCase(String name);

    // Filter by category name
    List<GroceryItem> findByCategory_Name(String categoryName);

    // All items with quantity below their min stock level
    @Query("SELECT g FROM GroceryItem g WHERE g.quantity < g.minStockLevel")
    List<GroceryItem> findLowStockItems();

    // Items completely out of stock
    @Query("SELECT g FROM GroceryItem g WHERE g.quantity = 0")
    List<GroceryItem> findOutOfStockItems();

    // Items expiring within N days
    @Query(value = "SELECT * FROM grocery_items g WHERE g.expiry_date <= DATE_ADD(CURDATE(), INTERVAL :days DAY) AND g.expiry_date >= CURDATE()", nativeQuery = true)
    List<GroceryItem> findExpiringSoon(@Param("days") int days);

    // Full text search across name and category
    @Query("SELECT g FROM GroceryItem g WHERE " +
           "LOWER(g.name) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
           "LOWER(g.category.name) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<GroceryItem> search(@Param("q") String query);
}
