package test;

import entities.Product;
import org.junit.Assert;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import services.ProductService;
import util.HibernateConfig;

public class ProductServiceTest {

    @Test
    public void testCreateProduct() {
        ApplicationContext ctx = new AnnotationConfigApplicationContext(HibernateConfig.class);
        ProductService service = ctx.getBean(ProductService.class);

        Product product = new Product();
        product.setName("Test Product");
        product.setPrice(200.0);

        boolean result = service.create(product);
        Assert.assertTrue(result);
        Assert.assertTrue(product.getId() > 0);
    }
}
