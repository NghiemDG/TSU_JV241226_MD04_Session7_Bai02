package ra.md4_ss07_ex01.model.repository;

import com.mysql.cj.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import ra.md4_ss07_ex01.model.entity.Category;

import java.util.List;

@Repository
public interface iCategoryRepo {
    List<Category> findAll();

    void save(Category category);

    List<Category> findByName(String name);

    void delete(long id);

    void update(Category category);
    Category findById(long id);
}
