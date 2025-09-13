package ra.md4_ss07_ex01.model.repository.impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.md4_ss07_ex01.model.entity.Category;
import ra.md4_ss07_ex01.model.repository.iCategoryRepo;

import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class CategoryRepoImpl implements iCategoryRepo {
    @Autowired
   private SessionFactory sessionFactory;

    @Override
    public List<Category> findAll() {
        Session session = sessionFactory.openSession();
        TypedQuery<Category> query = session.createQuery("select C from Category C", Category.class);
        List<Category> categories = query.getResultList();
        session.close();
        return categories;
    }

    @Override
    public void save(Category category) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try{
            session.save(category);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        }
        finally {
            session.close();
        }
    }

    @Override
    public List<Category> findByName(String name) {
        Session session = sessionFactory.openSession();
        TypedQuery<Category> query = session.createQuery("select c from Category c where c.cateName = :name", Category.class);
        query.setParameter("name", name);
        List<Category> categories = query.getResultList();
        session.close();
        return categories;
    }

    @Override
    public void delete(long id) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try{
            Category category = session.get(Category.class, id);
            if (category != null) {
                session.delete(category);
            }
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            session.close();
        }
    }

    @Override
    public void update(Category category) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try{
            session.update(category);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            session.close();
        }
    }

    @Override
    public Category findById(long id) {
        Session session = sessionFactory.openSession();
        Category category = session.get(Category.class, id);
        session.close();
        return category;
    }
}
