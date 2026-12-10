package comspring.restfulapim2.controller;

import comspring.restfulapim2.dto.ProductResponse;
import comspring.restfulapim2.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @GetMapping
    List<ProductResponse> getAllProduct(){
        return service.getAllProducts();
    }

    @GetMapping("/filter")
    List<ProductResponse> getAllAvailableProduct(
            @RequestParam (defaultValue = "true") boolean status,
            @RequestParam (defaultValue = "10") Integer qty
    ){
        return service.checkAvailability(status,qty);
    }
}
