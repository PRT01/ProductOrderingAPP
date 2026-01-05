package product_service;

import java.util.List;

public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getALL()
    {
       return repo.findAll();
    }
}
