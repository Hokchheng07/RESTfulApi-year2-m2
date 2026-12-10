package comspring.restfulapim2.service.impl;

import comspring.restfulapim2.domain.Category;
import comspring.restfulapim2.dto.CategoryResponse;
import comspring.restfulapim2.mapper.CategoryMapper;
import comspring.restfulapim2.repository.CategoryRepository;
import comspring.restfulapim2.service.CategoryService;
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

    private final CategoryRepository repository;
    private final CategoryMapper mapper;


    @Override
    @Transactional
    public CategoryResponse updateCategoryIconById(Integer id, String icon) {

        int newCategory = repository.updateCategoryIcon(id,icon);

        Category updatedCategory = repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Category Cannot be Found")
        );
        return mapper.toCategoryResponse(updatedCategory);
    }

    @Override
    public List<CategoryResponse> getAllCategoriesBySort(String name, Sort sort) {

        List<Category> categories = repository.filterCategories(name,sort);

        return categories.stream()
                .map(mapper::toCategoryResponse)
                .toList();
    }

    @Override
    public List<CategoryResponse> getAllCateogry() {
       return repository.findAll().stream().map(mapper::toCategoryResponse).toList();
    }
}
