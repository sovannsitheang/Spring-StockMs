package kh.edu.istad.restapi.controller;

import jakarta.validation.Valid;
import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.dto.CategoryUpdateIconRequest;
import kh.edu.istad.restapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PutMapping("/{id}/icon")
    public CategoryResponse updateIcon(@PathVariable Integer id,
                                       @Valid @RequestBody CategoryUpdateIconRequest request) {
        return categoryService.updateIcon(id, request);
    }

    @GetMapping
    public List<CategoryResponse> filterCategories(@RequestParam(defaultValue = "") String name,
                                                   @RequestParam(defaultValue = "id") String sortBy,
                                                   @RequestParam(defaultValue = "asc") String direction) {
        return categoryService.filterCategories(name, sortBy, direction);
    }
}