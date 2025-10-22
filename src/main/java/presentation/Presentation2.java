package presentation;

import dao.IDao;
import entities.Category;
import entities.Product;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class Presentation2 {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        // Récupération des DAO depuis Spring
        IDao<Product> productDao = context.getBean(IDao.class);
        IDao<Category> categoryDao = context.getBean(IDao.class);

        // Création d'une catégorie
        Category cat = new Category("Électronique");
        categoryDao.create(cat);

        // Création de produits
        Product product1 = new Product();
        product1.setName("Produit 1");
        product1.setPrice(100.0);
        productDao.create(product1);

        Product product2 = new Product("Laptop", 1200.0, cat);
        productDao.create(product2);

        // Affichage
        System.out.println("Produit sauvegardé : " + product1.getName());
        System.out.println("Produit sauvegardé : " + product2.getName() + " dans la catégorie " + product2.getCategory().getName());
    }
}
