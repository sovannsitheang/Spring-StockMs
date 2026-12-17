package kh.edu.istad.stockms.repository;

import kh.edu.istad.stockms.model.Category;
import kh.edu.istad.stockms.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testUpdateCategoryIcon() {
        categoryRepository.updateCategoryIcon(1, "electronics.png");

        Category category = categoryRepository.findById(1).orElseThrow();
        IO.println("Updated icon: " + category.getIcon());
    }

    @Test
    void testFilterCategories() {
        String name = "nic";
        Sort sort = Sort.by(Sort.Direction.DESC, "id", "name");
        List<Category> categories = categoryRepository.filterCategories(name, sort);
        categories.forEach(category -> {
            IO.println("Category found: " + category.getId() + " - " + category.getName());
        });
    }
}
