package com.examly.springapp.service;

import com.examly.springapp.model.StockEntry;
import com.examly.springapp.repository.StockEntryRepo;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StockEntryServiceImpl implements StockEntryService {

    private final StockEntryRepo repo;

    public StockEntryServiceImpl(StockEntryRepo repo) {
        this.repo = repo;
    }

    public StockEntry addStockEntry(StockEntry stockEntry) {
        return repo.save(stockEntry);
    }

    public List<StockEntry> getAllStockEntries() {
        return repo.findAll();
    }

    public StockEntry getStockEntryById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public StockEntry updateStockEntry(Long id, StockEntry stockEntry) {
        stockEntry.setStockEntryId(id);
        return repo.save(stockEntry);
    }

    public Page<StockEntry> getStockEntriesPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("stockEntryId"));
        return repo.findAll(pageable);
    }
}
