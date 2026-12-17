package kh.edu.istad.stockms.service;

import kh.edu.istad.stockms.dto.CategoryResponse;
import kh.edu.istad.stockms.dto.CategoryUpdateIconRequest;

import java.util.List;

public interface CategoryService {

    CategoryResponse updateIcon(Integer id, CategoryUpdateIconRequest request);

    List<CategoryResponse> filterCategories(String name, String sortBy, String direction);

}