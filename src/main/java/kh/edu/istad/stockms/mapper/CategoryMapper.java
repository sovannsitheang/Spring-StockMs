package kh.edu.istad.stockms.mapper;

import kh.edu.istad.stockms.dto.CategoryResponse;
import kh.edu.istad.stockms.model.Category;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryResponse mapCategoryToCategoryResponse(Category category);

    List<CategoryResponse> mapCategoryListToCategoryResponseList(List<Category> categories);
}