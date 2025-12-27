package com.examly.springapp.controller;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.service.WarehouseService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    private final WarehouseService service;

    public WarehouseController(WarehouseService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Warehouse> add(@RequestBody(required = false) Warehouse warehouse) {
        if (warehouse == null) return ResponseEntity.badRequest().build();
        return new ResponseEntity<>(service.addWarehouse(warehouse), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Warehouse>> getAll() {
        List<Warehouse> list = service.getAllWarehouses();
        if (list.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getWarehouseById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> update(@PathVariable Long id, @RequestBody Warehouse w) {
        return ResponseEntity.ok(service.updateWarehouse(id, w));
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<?> pagination(@PathVariable int page, @PathVariable int size) {
        return ResponseEntity.ok(service.getWarehousesPage(page, size));
    }
     @GetMapping("/location/{location}")
    public ResponseEntity<?> getWarehousesByLocation(@PathVariable String location) {

        List<Warehouse> warehouses = service.getWarehousesByLocation(location);

        if (warehouses.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No warehouses found at location: " + location);
        }

        return ResponseEntity.ok(warehouses);
    }

    @GetMapping("/location/{location}/name/{name}")
    public ResponseEntity<List<Warehouse>> getByLocationAndName(
            @PathVariable String location,
            @PathVariable String name) {

        return ResponseEntity.ok(
                service.getWarehouseByLocationAndName(location, name));
    }
}
