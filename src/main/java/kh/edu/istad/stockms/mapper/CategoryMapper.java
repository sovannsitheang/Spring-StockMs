package kh.edu.istad.restapi.mapper;

import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.model.Category;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryResponse mapCategoryToCategoryResponse(Category category);

    List<CategoryResponse> mapCategoryListToCategoryResponseList(List<Category> categories);
}