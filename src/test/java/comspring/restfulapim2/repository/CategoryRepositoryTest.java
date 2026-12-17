package comspring.restfulapim2.repository;

import comspring.restfulapim2.domain.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testFilterCategories() {
        String name = "da";
        Sort sort = Sort.by(Sort.Direction.DESC, "id", "name");
        List<Category> categories = categoryRepository.filterCategories(name, sort);
        categories.forEach(category -> {
            IO.println("Category found: " + category.getId() + " - " + category.getName());
        });
    }

    @Test
    @Transactional
    void testUpdateCategoryTest(){
        Integer id = 1;
        String icon = "soda.png";
        categoryRepository.updateCategoryIcon(id,icon);

    }
}
