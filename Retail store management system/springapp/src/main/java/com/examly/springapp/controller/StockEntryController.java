package com.examly.springapp.controller;

import com.examly.springapp.model.StockEntry;
import com.examly.springapp.service.StockEntryService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-entries")
public class StockEntryController {

    private final StockEntryService service;

    public StockEntryController(StockEntryService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<StockEntry> add(@RequestBody(required = false) StockEntry se) {
        if (se == null) return ResponseEntity.badRequest().build();
        return new ResponseEntity<>(service.addStockEntry(se), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<StockEntry>> getAll() {
        List<StockEntry> list = service.getAllStockEntries();
        if (list.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockEntry> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStockEntryById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StockEntry> update(@PathVariable Long id, @RequestBody StockEntry se) {
        return ResponseEntity.ok(service.updateStockEntry(id, se));
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<?> pagination(@PathVariable int page, @PathVariable int size) {
        return ResponseEntity.ok(service.getStockEntriesPage(page, size));
    }
}
