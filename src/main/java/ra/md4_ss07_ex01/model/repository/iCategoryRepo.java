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
    public List<Category> findAll();
    public void save(Category category);
    public List<Category> findByName(String name);
}
