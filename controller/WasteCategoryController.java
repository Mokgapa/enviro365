package com.enviro.assessment.grad001.lawrencemokgapa.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.enviro.assessment.grad001.lawrencemokgapa.model.WasteCategory;
import com.enviro.assessment.grad001.lawrencemokgapa.service.WasteCategoryService;

@RestController
@RequestMapping("/api/waste-categories")
public class WasteCategoryController {

    private final WasteCategoryService service;

    public WasteCategoryController(WasteCategoryService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<WasteCategory> create(
            @Valid @RequestBody WasteCategory category) {
        return ResponseEntity.ok(service.create(category));
    }

    // READ ALL
    @GetMapping
    public List<WasteCategory> getAll() {
        return service.getAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public WasteCategory getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public WasteCategory update(
            @PathVariable Long id,
            @Valid @RequestBody WasteCategory category) {
        return service.update(id, category);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

