package com.vamsi.e_com.service;

import com.vamsi.e_com.model.Product;
import com.vamsi.e_com.repository.productRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class productService {
    @Autowired
    private productRepository prod;
    public List<Product> getAllProducts()
    {
        return prod.findAll();
    }
    public Product getProductById(int id)
    {
        return prod.findById(id).orElse( new Product());
    }
    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return prod.save(product);
    }
    public void deleteProductById(int Id)
    {
        prod.deleteById(Id);
    }


    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
        Product product1 = getProductById(id);
        if(product1==null)
        {
            return null;
        }
        else
        {
            addProduct(product,imageFile);
            return getProductById(id);
        }
    }

    public List<Product> searchProducts(String keyword) {
       return  prod.searchProducts(keyword);

    }
}
