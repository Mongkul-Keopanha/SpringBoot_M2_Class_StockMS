package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.CategoryResponse;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface CategoryService {

    CategoryResponse updateCategoryIconById(Integer id, String icon);
    List<CategoryResponse> getAllCategoriesBySort(String name, Sort sort);
    List<CategoryResponse> getAllCategories();

}
