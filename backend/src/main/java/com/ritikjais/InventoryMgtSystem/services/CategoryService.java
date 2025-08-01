package com.ritikjais.InventoryMgtSystem.services;

import com.ritikjais.InventoryMgtSystem.dtos.CategoryDTO;
import com.ritikjais.InventoryMgtSystem.dtos.Response;

public interface CategoryService {

    Response createCategory(CategoryDTO categoryDTO);

    Response getAllCategories();

    Response getCategoryById(Long id);

    Response updateCategory(Long id, CategoryDTO categoryDTO);

    Response deleteCategory(Long id);
}
