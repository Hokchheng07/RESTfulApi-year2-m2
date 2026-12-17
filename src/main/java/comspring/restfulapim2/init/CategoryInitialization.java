package comspring.restfulapim2.init;


import comspring.restfulapim2.domain.Category;
import comspring.restfulapim2.repository.CategoryRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class CategoryInitialization {
    private final CategoryRepository categoryRepository;
    @PostConstruct
    void init(){
        log.info("Initializing Category Data");
        Category category1 = new Category();
        category1.setName("Juice");
        category1.setIcon("Juice.png");

        Category category2 = new Category();
        category2.setName("Vegetable");
        category2.setIcon("Vegetable.png");

        Category category3 = new Category();
        category3.setName("Soda");
        category3.setIcon("Soda.png");


        if(categoryRepository.count() == 0){
            categoryRepository.save(category1);
            categoryRepository.save(category2);
            categoryRepository.save(category3);
        }


    }

}
