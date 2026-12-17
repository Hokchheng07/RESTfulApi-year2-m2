package comspring.restfulapim2.service.impl;

import comspring.restfulapim2.dto.ProductResponse;
import comspring.restfulapim2.mapper.ProductMapper;
import comspring.restfulapim2.repository.ProductRepository;
import comspring.restfulapim2.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    private final ProductMapper mapper;

    @Override
    public List<ProductResponse> getAllProducts() {
        return repository.findAll().stream().map(mapper::toProductResponse).toList();
    }

    @Override
    public List<ProductResponse> checkAvailability(boolean status, Integer qty) {



        return repository.findAvailableProducts(status,qty).stream().map(mapper::toProductResponse).toList();
    }
}
