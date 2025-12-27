package com.examly.springapp.service;

import com.examly.springapp.model.StockEntry;
import org.springframework.data.domain.Page;
import java.util.List;

public interface StockEntryService {
    StockEntry addStockEntry(StockEntry stockEntry);
    List<StockEntry> getAllStockEntries();
    StockEntry getStockEntryById(Long id);
    StockEntry updateStockEntry(Long id, StockEntry stockEntry);
    Page<StockEntry> getStockEntriesPage(int page, int size);
}
