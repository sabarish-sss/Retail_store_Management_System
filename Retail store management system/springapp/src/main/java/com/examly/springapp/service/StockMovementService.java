package com.examly.springapp.service;

import com.examly.springapp.model.StockMovement;
import org.springframework.data.domain.Page;
import java.util.List;

public interface StockMovementService {
    StockMovement addStockMovement(StockMovement stockMovement);
    List<StockMovement> getAllStockMovements();
    StockMovement getStockMovementById(Long id);
    StockMovement updateStockMovement(Long id, StockMovement stockMovement);
    Page<StockMovement> getStockMovementsPage(int page, int size);
}
