package com.examly.springapp.service;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepo repo;

    public WarehouseServiceImpl(WarehouseRepo repo) {
        this.repo = repo;
    }

    public Warehouse addWarehouse(Warehouse warehouse) {
        return repo.save(warehouse);
    }

    public List<Warehouse> getAllWarehouses() {
        return repo.findAll();
    }

    public Warehouse getWarehouseById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Warehouse updateWarehouse(Long id, Warehouse warehouse) {
        warehouse.setWarehouseId(id);
        return repo.save(warehouse);
    }

    public Page<Warehouse> getWarehousesPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("warehouseId"));
        return repo.findAll(pageable);
    }
    @Override
public List<Warehouse> getWarehousesByLocation(String location) {
    return repo.findByLocation(location);
}


@Override
public List<Warehouse> getWarehouseByLocationAndName(String location, String name) {
    return repo.findByLocationAndName(location, name);
}

}
