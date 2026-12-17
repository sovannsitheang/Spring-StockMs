package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.dto.CategoryUpdateIconRequest;

import java.util.List;

public interface CategoryService {

    CategoryResponse updateIcon(Integer id, CategoryUpdateIconRequest request);

    List<CategoryResponse> filterCategories(String name, String sortBy, String direction);

}