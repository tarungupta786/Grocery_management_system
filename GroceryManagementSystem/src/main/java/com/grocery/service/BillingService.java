package com.grocery.service;

import com.grocery.model.*;
import com.grocery.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class BillingService {

    @Autowired private BillRepository     billRepo;
    @Autowired private GroceryItemRepository itemRepo;

    // DTO records
    public record BillRequestDTO(List<BillLineDTO> lines) {}
    public record BillLineDTO(Integer itemId, Double quantity) {}

    @Transactional
    public Bill createBill(BillRequestDTO request) {
        List<BillItem> billItems = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (BillLineDTO line : request.lines()) {
            GroceryItem item = itemRepo.findById(line.itemId())
                .orElseThrow(() -> new RuntimeException("Item not found: " + line.itemId()));

            if (item.getQuantity() < line.quantity())
                throw new IllegalArgumentException("Not enough stock for: " + item.getName()
                    + ". Available: " + item.getQuantity() + " " + item.getUnit());

            BigDecimal subtotal = item.getPricePerUnit()
                .multiply(BigDecimal.valueOf(line.quantity()));
            total = total.add(subtotal);

            BillItem bi = BillItem.builder()
                .item(item)
                .quantity(line.quantity())
                .unitPrice(item.getPricePerUnit())
                .subtotal(subtotal)
                .build();

            billItems.add(bi);

            // Deduct stock
            item.setQuantity(item.getQuantity() - line.quantity());
            itemRepo.save(item);
        }

        Bill bill = Bill.builder()
            .totalAmount(total)
            .billItems(billItems)
            .build();

        billItems.forEach(bi -> bi.setBill(bill));
        return billRepo.save(bill);
    }

    public List<Bill> getAllBills() {
        return billRepo.findAllByOrderByCreatedAtDesc();
    }

    public Bill getBillById(Integer id) {
        return billRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Bill not found: " + id));
    }
}
