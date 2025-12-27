package com.examly.springapp.service;

import com.examly.springapp.model.StockMovement;
import com.examly.springapp.repository.StockMovementRepo;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StockMovementServiceImpl implements StockMovementService {

    private final StockMovementRepo repo;

    public StockMovementServiceImpl(StockMovementRepo repo) {
        this.repo = repo;
    }

    public StockMovement addStockMovement(StockMovement stockMovement) {
        return repo.save(stockMovement);
    }

    public List<StockMovement> getAllStockMovements() {
        return repo.findAll();
    }

    public StockMovement getStockMovementById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public StockMovement updateStockMovement(Long id, StockMovement stockMovement) {
        stockMovement.setStockMovementId(id);
        return repo.save(stockMovement);
    }

    public Page<StockMovement> getStockMovementsPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("stockMovementId"));
        return repo.findAll(pageable);
    }
}
