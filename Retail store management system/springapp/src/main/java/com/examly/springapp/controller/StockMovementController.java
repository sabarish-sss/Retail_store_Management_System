package com.examly.springapp.controller;

import com.examly.springapp.model.StockMovement;
import com.examly.springapp.service.StockMovementService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-movements")
public class StockMovementController {

    private final StockMovementService service;

    public StockMovementController(StockMovementService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<StockMovement> add(@RequestBody(required = false) StockMovement sm) {
        if (sm == null) return ResponseEntity.badRequest().build();
        return new ResponseEntity<>(service.addStockMovement(sm), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<StockMovement>> getAll() {
        List<StockMovement> list = service.getAllStockMovements();
        if (list.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockMovement> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStockMovementById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StockMovement> update(@PathVariable Long id, @RequestBody StockMovement sm) {
        return ResponseEntity.ok(service.updateStockMovement(id, sm));
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<?> pagination(@PathVariable int page, @PathVariable int size) {
        return ResponseEntity.ok(service.getStockMovementsPage(page, size));
    }
}
