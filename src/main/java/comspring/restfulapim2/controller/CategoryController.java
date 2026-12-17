package comspring.restfulapim2.controller;

import comspring.restfulapim2.dto.CategoryResponse;
import comspring.restfulapim2.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService service;

    @GetMapping
    List<CategoryResponse> getAllCategory(){
        return service.getAllCateogry();
    }

    @GetMapping("/sort")
    List<CategoryResponse> sortCategory(
            @RequestParam (required = false) String name,
            @ParameterObject Sort sort
    ){
        return service.getAllCategoriesBySort(name, sort);
    }
//    Update Category Icon
    @ResponseStatus(HttpStatus.PARTIAL_CONTENT)
    @PatchMapping("/icons")
    CategoryResponse updateCategoryIconById(
            @RequestParam (required = true) Integer id,
            @RequestParam (required = true)  String icon){

        return service.updateCategoryIconById(id,icon);

    }

}
