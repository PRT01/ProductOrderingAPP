package product_service;

import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public class ProductController {

private final ProductService productService;

public ProductController(ProductService productService)
{
    this.productService=productService;
}
    @GetMapping
    public List<Product> getAll()
    {
      return productService.getALL();
    }
}
