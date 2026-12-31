
package com.vinay7.billingsoftwaresb.service.impl;

import com.vinay7.billingsoftwaresb.entity.CategoryEntity;
import com.vinay7.billingsoftwaresb.io.CategoryRequest;
import com.vinay7.billingsoftwaresb.io.CategoryResponse;
import com.vinay7.billingsoftwaresb.repository.CategoryRepository;
import com.vinay7.billingsoftwaresb.service.CategoryService;
import com.vinay7.billingsoftwaresb.service.FileUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final FileUploadService fileUploadService;

    @Override
    public CategoryResponse add(CategoryRequest request, MultipartFile file) {

        String imgUrl = null;

        if (file != null && !file.isEmpty()) {
            imgUrl = fileUploadService.uploadFile(file);
        }

        CategoryEntity newCategory = convertToEntity(request);
        newCategory.setImgUrl(imgUrl);

        newCategory = categoryRepository.save(newCategory);

        return convertToResponse(newCategory);
    }

    @Override
    public List<CategoryResponse> read() {
        return categoryRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    public void delete(String categoryId) {

        CategoryEntity existingCategory = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(() -> new RuntimeException(
                        "Category not found: " + categoryId
                ));

        if (existingCategory.getImgUrl() != null
                && !existingCategory.getImgUrl().isBlank()) {
            fileUploadService.deleteFile(existingCategory.getImgUrl());
        }

        categoryRepository.delete(existingCategory);
    }

    @Override
    public CategoryResponse edit(String categoryId, CategoryRequest request, MultipartFile file) {

        CategoryEntity existingCategory = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(() -> new RuntimeException(
                        "Category not found with id: " + categoryId
                ));

        existingCategory.setName(request.getName());
        existingCategory.setDescription(request.getDescription());
        existingCategory.setBgColor(request.getBgColor());

        String oldImgUrl = existingCategory.getImgUrl();

        if (file != null && !file.isEmpty()) {
            String newImgUrl = fileUploadService.uploadFile(file);
            existingCategory.setImgUrl(newImgUrl);
        }

        existingCategory = categoryRepository.save(existingCategory);

        if (file != null && !file.isEmpty()
                && oldImgUrl != null && !oldImgUrl.isBlank()) {
            fileUploadService.deleteFile(oldImgUrl);
        }

        return convertToResponse(existingCategory);
    }

    private CategoryResponse convertToResponse(CategoryEntity category) {
        return CategoryResponse.builder()
                .categoryId(category.getCategoryId())
                .name(category.getName())
                .description(category.getDescription())
                .bgColor(category.getBgColor())
                .imgUrl(category.getImgUrl())
                .createdAt(category.getCreatedAt())
                .updatedAt(category.getUpdatedAt())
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
