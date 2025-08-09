package com.piyush.Ecomm.servive;

import com.piyush.Ecomm.model.Product;
import com.piyush.Ecomm.repo.Productrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    Productrepo productrepo;

    public List<Product> getAllProduct() {
        return productrepo.findAll();
    }

    public Product getProductById(Long id) {
        return productrepo.findById(id).orElse(null);
    }

    public Product addProduct(Product product) {
        return productrepo.save(product);
    }

    public void deleteProduct(long id) {
        productrepo.deleteById(id);
    }
}
