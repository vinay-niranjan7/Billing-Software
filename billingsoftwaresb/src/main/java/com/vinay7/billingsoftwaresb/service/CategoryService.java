package com.vinay7.billingsoftwaresb.service;

import com.vinay7.billingsoftwaresb.io.CategoryRequest;
import com.vinay7.billingsoftwaresb.io.CategoryResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CategoryService {

    CategoryResponse add(CategoryRequest request, MultipartFile file);

    List<CategoryResponse> read();

    void delete(String categoryId);

    CategoryResponse edit(String categoryId, CategoryRequest request, MultipartFile file);
}
