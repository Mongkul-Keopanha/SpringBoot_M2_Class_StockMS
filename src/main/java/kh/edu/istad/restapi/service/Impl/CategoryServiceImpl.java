package kh.edu.istad.restapi.service.Impl;

import jakarta.transaction.Transactional;
import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.mapper.CategoryMapper;
import kh.edu.istad.restapi.model.Category;
import kh.edu.istad.restapi.repository.CategoryRepository;
import kh.edu.istad.restapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    @Transactional
    public CategoryResponse updateCategoryIconById(Integer id, String icon) {
        int newCategory = categoryRepository.updateCategoryIcon(id, icon);

        Category updatedCategory = categoryRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Category Cannot be Found")
        );
        return categoryMapper.toCategoryResponse(updatedCategory);
    }

    @Override
    public List<CategoryResponse> getAllCategoriesBySort(String name, Sort sort) {
        List<Category> categories = categoryRepository.filterCategoriesByName(name, sort);

        return categories.stream()
                .map(categoryMapper::toCategoryResponse)
                .toList();
    }

    @Override
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream().map(categoryMapper::toCategoryResponse).toList();
    }
}
