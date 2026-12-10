package comspring.restfulapim2.service;

import comspring.restfulapim2.dto.ProductResponse;

import java.util.List;

public interface ProductService {
    List<ProductResponse> getAllProducts();

    List<ProductResponse> checkAvailability(boolean status, Integer qty);
}
