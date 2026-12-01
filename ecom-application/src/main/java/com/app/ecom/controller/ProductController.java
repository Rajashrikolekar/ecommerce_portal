package com.app.ecom.controller;
import com.app.ecom.dto.ProductRequest;
import com.app.ecom.dto.ProductResponse;
import com.app.ecom.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;
    @PostMapping
    public ResponseEntity<ProductResponse>createProduct(@RequestBody ProductRequest productRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.createproduct(productRequest));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>>getProducts(){
        return ResponseEntity.status(HttpStatus.OK).body(productService.getAllProducts());
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse>updateProduct(@RequestBody ProductRequest productRequest,@PathVariable long id){
        return productService.updateProduct(id,productRequest).map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteProduct(@PathVariable long id){
        boolean deleteProduct=productService.deleteProduct(id);
        return deleteProduct?ResponseEntity.status(HttpStatus.NO_CONTENT).build():ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>>searchProduct(@RequestParam String  keyword){
        List<ProductResponse>products=productService.searchProducts(keyword);
        return ResponseEntity.status(HttpStatus.OK).body(products);

    }
}
