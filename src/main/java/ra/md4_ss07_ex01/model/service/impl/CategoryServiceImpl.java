package ra.md4_ss07_ex01.model.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.md4_ss07_ex01.model.entity.Category;
import ra.md4_ss07_ex01.model.repository.impl.CategoryRepoImpl;
import ra.md4_ss07_ex01.model.service.iCategoryService;

import java.util.List;

@Service
public class CategoryServiceImpl implements iCategoryService {
    @Autowired
    CategoryRepoImpl categoryRepo;

    @Override
    public List<Category> findAll() {
        return categoryRepo.findAll();
    }

    @Override
    public void save(Category category) {
        categoryRepo.save(category);
    }

    @Override
    public List<Category> findByCategoryName(String categoryName) {
        return categoryRepo.findByName(categoryName);
    }

    @Override
    public void delete(long id) {
        categoryRepo.delete(id);
    }

    @Override
    public void update(Category category) {
        categoryRepo.update(category);
    }

    @Override
    public Category findById(long id) {
        return categoryRepo.findById(id);
    }
}
