package kh.edu.istad.stockms.service.impl;

import kh.edu.istad.stockms.dto.CategoryResponse;
import kh.edu.istad.stockms.dto.CategoryUpdateIconRequest;
import kh.edu.istad.stockms.mapper.CategoryMapper;
import kh.edu.istad.stockms.model.Category;
import kh.edu.istad.stockms.repository.CategoryRepository;
import kh.edu.istad.stockms.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    @Transactional
    public CategoryResponse updateIcon(Integer id, CategoryUpdateIconRequest request) {
        if (!categoryRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found");
        }
        categoryRepository.updateCategoryIcon(id, request.icon());
        Category category = categoryRepository.findById(id).orElseThrow();
        return categoryMapper.mapCategoryToCategoryResponse(category);
    }

    @Override
    public List<CategoryResponse> filterCategories(String name, String sortBy, String direction) {
        Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
        return categoryMapper.mapCategoryListToCategoryResponseList(
                categoryRepository.filterCategories(name, sort));
    }

}