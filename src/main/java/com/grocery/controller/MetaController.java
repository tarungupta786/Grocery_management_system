package com.grocery.controller;

import com.grocery.model.Category;
import com.grocery.model.Supplier;
import com.grocery.repository.CategoryRepository;
import com.grocery.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class MetaController {

    @Autowired private CategoryRepository categoryRepo;
    @Autowired private SupplierRepository  supplierRepo;

    // GET /api/categories
    @GetMapping("/api/categories")
    public ResponseEntity<List<Category>> getCategories() {
        return ResponseEntity.ok(categoryRepo.findAll());
    }

    // GET /api/suppliers
    @GetMapping("/api/suppliers")
    public ResponseEntity<List<Supplier>> getSuppliers() {
        return ResponseEntity.ok(supplierRepo.findAll());
    }
}
