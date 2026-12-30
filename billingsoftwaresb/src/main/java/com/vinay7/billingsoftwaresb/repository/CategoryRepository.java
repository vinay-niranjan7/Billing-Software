package com.vinay7.billingsoftwaresb.repository;

import com.vinay7.billingsoftwaresb.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {

    Optional<CategoryEntity> findByCategoryId (String categoryId);
}
