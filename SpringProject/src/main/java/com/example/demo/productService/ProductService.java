package com.example.demo.productService;

import com.example.demo.Model.Product;
import com.example.demo.Repository.Repository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private Repository repo;

    //Create
     public Product createProduct(Product product){
         return repo.save(product);
     }

     //getallproducts

     public List<Product> getAllProducts() {
         return repo.findAll();
     }

    //Update
    public Product updateProduct(int id,Product newProduct){

         Product product =repo.findById(id).orElse(null);

         if(product!=null){
            product.setProdName(newProduct.getProdName());

            product.setProdPrice(newProduct.getProdPrice());

         }
         return repo.save(product);
    }

    //ReadById

    public Product getProductById(int id){
         return repo.findById(id).orElse(null);
    }

    //Delete
    public void deleteProduct(int id){
         repo.deleteById(id);
    }
}
