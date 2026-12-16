package kh.edu.istad.restapi.controller;

import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping
    List<CategoryResponse> getAllCategory(){
        return categoryService.getAllCategories();
    }

    @GetMapping("/sort")
    List<CategoryResponse> sortCategory(
            @RequestParam (required = false) String name,
            @ParameterObject Sort sort
    ){
        return categoryService.getAllCategoriesBySort(name, sort);
    }
    //    Update Category Icon
    @ResponseStatus(HttpStatus.PARTIAL_CONTENT)
    @PatchMapping("/icons")
    CategoryResponse updateCategoryIconById(
            @RequestParam (required = true) Integer id,
            @RequestParam (required = true)  String icon){

        return categoryService.updateCategoryIconById(id,icon);

    }

}