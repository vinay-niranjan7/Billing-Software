package com.vinay7.billingsoftwaresb.service.impl;

import com.vinay7.billingsoftwaresb.entity.CategoryEntity;
import com.vinay7.billingsoftwaresb.io.CategoryRequest;
import com.vinay7.billingsoftwaresb.io.CategoryResponse;
import com.vinay7.billingsoftwaresb.repository.CategoryRepository;
import com.vinay7.billingsoftwaresb.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public CategoryResponse add(CategoryRequest request) {
        CategoryEntity newCategory = convertToEntity(request);
        newCategory = categoryRepository.save(newCategory);
        return convertToResponse(newCategory);
    }

    @Override
    public List<CategoryResponse> read() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryEntity -> convertToResponse(categoryEntity))
                .collect(Collectors.toList());
    }

    @Override
    public void delete(String categoryId) {
        CategoryEntity existingCategory = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found: "+ categoryId));
        categoryRepository.delete(existingCategory);
    }

    @Override
    public CategoryResponse edit(String categoryId, CategoryRequest request) {
        CategoryEntity existingCategory = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));

        existingCategory.setName(request.getName());
        existingCategory.setDescription(request.getDescription());
        existingCategory.setBgColor(request.getBgColor());

        existingCategory = categoryRepository.save(existingCategory);

        return CategoryResponse.builder()
                .categoryId(existingCategory.getCategoryId())
                .name(existingCategory.getName())
                .description(existingCategory.getDescription())
                .bgColor(existingCategory.getBgColor())
                .imgUrl(existingCategory.getImgUrl())
                .createdAt(existingCategory.getCreatedAt())
                .updatedAt(existingCategory.getUpdatedAt())
                .build();
    }

    private CategoryResponse convertToResponse(CategoryEntity newCategory) {
        return CategoryResponse.builder()
                .categoryId(newCategory.getCategoryId())
                .name(newCategory.getName())
                .description(newCategory.getDescription())
                .bgColor(newCategory.getBgColor())
                .imgUrl(newCategory.getImgUrl())
                .createdAt(newCategory.getCreatedAt())
                .updatedAt(newCategory.getUpdatedAt())
                .build();
    }

    private CategoryEntity convertToEntity(CategoryRequest request) {
        return CategoryEntity.builder()
                .categoryId(UUID.randomUUID().toString())
                .name(request.getName())
                .description(request.getDescription())
                .bgColor(request.getBgColor())
                .build();
    }
}
