package comspring.restfulapim2.mapper;


import comspring.restfulapim2.domain.Product;
import comspring.restfulapim2.dto.ProductResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductResponse toProductResponse(Product product);

}
