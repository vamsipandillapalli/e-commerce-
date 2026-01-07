package com.vamsi.e_com.controller;

import com.vamsi.e_com.model.Product;
import com.vamsi.e_com.service.productService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;
import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class productController {
    @Autowired
    private productService service;
    @RequestMapping("/")
    public String great()
    {
        return "hello world";
    }
    @GetMapping("/products")
    public List<Product> getProducts()
    {
        return service.getAllProducts();
    }
    @GetMapping("/product/{prodid}/image")
    public ResponseEntity<byte[]> getImageByProductId(@PathVariable int prodid) {

        Product prod = service.getProductById(prodid);

        if (prod == null || prod.getImageData() == null || prod.getImageType() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(prod.getImageType()))
                .body(prod.getImageData());
    }


    @PostMapping("product/add")
    public ResponseEntity<?> addProduct(
            @RequestPart Product product, @RequestPart MultipartFile imageFile)
    {
        try
        {
            Product product1 = service.addProduct(product,imageFile);
            return new  ResponseEntity<>(product1,HttpStatus.CREATED);
        }
        catch(Exception e)
        {
            return new  ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Product product = service.getProductById(id);

        if (product == null) {
            return ResponseEntity.notFound().build(); // 404
        }

        return ResponseEntity.ok(product); // 200
    }
    @PutMapping("/product/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable int id,@RequestPart Product product,
                                           @RequestPart MultipartFile imageFile) throws IOException {
        Product product1 = service.updateProduct(id,product,imageFile);
        if(product1!=null){
            return new  ResponseEntity<>("updated",HttpStatus.OK);

        }
        else {
        return new  ResponseEntity<>("not found",HttpStatus.BAD_REQUEST);
    }
    }
    @DeleteMapping("product/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable int id)
    {
        try {
            service.deleteProductById(id);
            return ResponseEntity.ok("deleted");
        }
        catch(Exception e)
        {
            return new  ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
     @GetMapping("products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword)
     {
         System.out.println("search with"+keyword);
         List<Product> products = service.searchProducts(keyword);
         return new ResponseEntity<>(products,HttpStatus.OK);
     }


}
