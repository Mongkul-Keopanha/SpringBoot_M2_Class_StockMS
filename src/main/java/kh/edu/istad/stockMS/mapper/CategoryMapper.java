package kh.edu.istad.stockMS.mapper;

import kh.edu.istad.stockMS.dto.CategoryResponse;
import kh.edu.istad.stockMS.model.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponse toCategoryResponse(Category category);

}
