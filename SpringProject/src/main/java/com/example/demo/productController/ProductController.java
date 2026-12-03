package com.example.demo.productController;

import com.example.demo.Model.Product;
import com.example.demo.productService.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")

public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping("/register")
    public Product createProduct(@RequestBody Product product){
        return service.createProduct(product);
    }

    @GetMapping("{id}")
    public Product getProductById(@PathVariable int id){
        return service.getProductById(id);
    }

    @GetMapping("/all")
    public List<Product> getAllProducts(){
        return service.getAllProducts();
    }

    @PutMapping("{id}")
    public Product updateProductById(@PathVariable int id,@RequestBody Product product){
        return service.updateProduct(id,product);
    }

    @DeleteMapping("{id}")
    public String deleteById(@PathVariable int id){
         service.deleteProduct(id);

         return "Product was removed Successfully";
    }
}

