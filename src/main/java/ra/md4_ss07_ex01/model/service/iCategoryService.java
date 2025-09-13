package ra.md4_ss07_ex01.model.service;

import org.springframework.stereotype.Service;
import ra.md4_ss07_ex01.model.entity.Category;

import java.util.List;

@Service
public interface iCategoryService {
    List<Category> findAll();

    void save(Category category);

    List<Category> findByCategoryName(String categoryName);

    void delete(long id);

    void update(Category category);
    Category findById(long id);
}
