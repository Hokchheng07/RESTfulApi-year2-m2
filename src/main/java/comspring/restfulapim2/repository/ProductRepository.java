package comspring.restfulapim2.repository;

import comspring.restfulapim2.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("""
        SELECT p
        FROM Product AS p
        WHERE p.isAvailable = :isAvailable AND p.quantity > :quantity
    """)
    List<Product> findAvailableProducts(Boolean isAvailable,
                                        Integer quantity);

}
