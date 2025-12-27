package com.examly.springapp.service;

import com.examly.springapp.model.Warehouse;
import org.springframework.data.domain.Page;
import java.util.List;

public interface WarehouseService {
    Warehouse addWarehouse(Warehouse warehouse);
    List<Warehouse> getAllWarehouses();
    List<Warehouse> getWarehousesByLocation(String location);
List<Warehouse> getWarehouseByLocationAndName(String location, String name);

    Warehouse getWarehouseById(Long id);
    Warehouse updateWarehouse(Long id, Warehouse warehouse);
    Page<Warehouse> getWarehousesPage(int page, int size);
}
