package comspring.restfulapim2.mapper;


import comspring.restfulapim2.domain.Category;
import comspring.restfulapim2.dto.CategoryResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring" )

public interface CategoryMapper {

    CategoryResponse toCategoryResponse(Category category);


}
