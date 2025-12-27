package com.enviro.assessment.grad001.lawrencemokgapa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.enviro.assessment.grad001.lawrencemokgapa.model.WasteCategory;

public interface WasteCategoryRepository
        extends JpaRepository<WasteCategory, Long> {
}

