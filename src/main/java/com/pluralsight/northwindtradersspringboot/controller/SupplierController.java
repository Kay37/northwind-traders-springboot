package com.pluralsight.northwindtradersspringboot.controller;

import com.pluralsight.northwindtradersspringboot.model.Supplier;
import com.pluralsight.northwindtradersspringboot.service.SupplierService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private SupplierService supplierService;

    public SupplierController(SupplierService suppplierService) {
        this.supplierService = suppplierService;
    }

    @GetMapping
    public List<Supplier> getAllCategories(){
        return supplierService.getAllSuppliers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getCategoryById(@PathVariable int id) {
        return supplierService.getSupplierById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Supplier> createCategory(@RequestBody Supplier supplier) {
        try {
            Supplier createdSupplier = supplierService.createSuppler(supplier);
            return ResponseEntity.status(HttpStatus.CREATED).body(supplier);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().build();
        }
    }

}
