package com.enviro.assessment.grad001.lawrencemokgapa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.enviro.assessment.grad001.lawrencemokgapa.model.WasteCategory;
import com.enviro.assessment.grad001.lawrencemokgapa.repository.WasteCategoryRepository;

@Service
public class WasteCategoryService {

    private final WasteCategoryRepository repository;

    public WasteCategoryService(WasteCategoryRepository repository) {
        this.repository = repository;
    }

    public WasteCategory create(WasteCategory category) {
        return repository.save(category);
    }

    public List<WasteCategory> getAll() {
        return repository.findAll();
    }

    public WasteCategory getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Waste category not found"));
    }

    public WasteCategory update(Long id, WasteCategory category) {
        WasteCategory existing = getById(id);
        existing.setName(category.getName());
        existing.setDescription(category.getDescription());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
