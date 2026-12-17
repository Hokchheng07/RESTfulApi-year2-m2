package comspring.restfulapim2.init;


import comspring.restfulapim2.domain.Category;
import comspring.restfulapim2.domain.Product;
import comspring.restfulapim2.repository.CategoryRepository;
import comspring.restfulapim2.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
@Slf4j
@RequiredArgsConstructor
@DependsOn("categoryInitialization") // categories must exist before products reference them
public class ProductInitialization {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @PostConstruct
    void init() {
        if (productRepository.count() > 0) {
            return;
        }
        log.info("Initializing Product Data");

        Map<String, Category> categories = categoryRepository.findAll().stream()
                .collect(Collectors.toMap(Category::getName, Function.identity()));

        List<Product> products = List.of(
                product("Orange Juice", "Fresh squeezed orange juice", "2.50", 40, true, categories.get("Juice")),
                product("Apple Juice", "100% pressed apple juice", "2.25", 0, false, categories.get("Juice")),
                product("Carrot", "Organic carrots, 1kg bag", "1.80", 60, true, categories.get("Vegetable")),
                product("Broccoli", "Fresh green broccoli", "2.10", 15, true, categories.get("Vegetable")),
                product("Coca-Cola", "Classic cola, 330ml can", "1.00", 120, true, categories.get("Soda")),
                product("Sprite", "Lemon-lime soda, 330ml can", "1.00", 5, false, categories.get("Soda"))
        );

        productRepository.saveAll(products);
    }

    private Product product(String name, String description, String price,
                            Integer quantity, Boolean isAvailable, Category category) {
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(new BigDecimal(price));
        product.setQuantity(quantity);
        product.setIsAvailable(isAvailable);
        product.setCategory(category);
        return product;
    }
}
