package services;

import dao.IDao;
import entities.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service // Spring va détecter ce service
@Transactional // pour gérer les transactions automatiquement
public class ProductService implements IDao<Product> {

    @Autowired
    private SessionFactory sessionFactory; // Injecte la session Hibernate

    @Override
    public boolean create(Product o) {
        sessionFactory.getCurrentSession().save(o);
        return true;
    }

    @Override
    public boolean delete(Product o) {
        sessionFactory.getCurrentSession().delete(o);
        return true;
    }

    @Override
    public boolean update(Product o) {
        sessionFactory.getCurrentSession().update(o);
        return true;
    }

    @Override
    public Product findById(int id) {
        return sessionFactory.getCurrentSession().get(Product.class, id);
    }

    @Override
    public List<Product> findAll() {
        return sessionFactory.getCurrentSession().createQuery("from Product", Product.class).list();
    }
}
