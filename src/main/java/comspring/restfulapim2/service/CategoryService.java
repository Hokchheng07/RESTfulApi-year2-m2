package comspring.restfulapim2.service;

import comspring.restfulapim2.dto.CategoryResponse;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface CategoryService
{
    CategoryResponse updateCategoryIconById(Integer id, String icon);

    List<CategoryResponse> getAllCategoriesBySort(String name, Sort sort);

    List<CategoryResponse> getAllCateogry();
}
