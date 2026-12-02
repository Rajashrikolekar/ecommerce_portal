package com.app.ecom.controller;

import com.app.ecom.dto.CartItemRequest;
import com.app.ecom.model.CartItem;
import com.app.ecom.model.Product;
import com.app.ecom.service.CartService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @PostMapping
    public ResponseEntity<String>addToCart(@RequestHeader("X-User-ID")String userId,@RequestBody CartItemRequest cartItemRequest){
        if(!cartService.addToCart(userId,cartItemRequest)){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Product out of stock or product not found or user not found");
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/item/{productId}")
    public ResponseEntity<Void>removeFromCart(@RequestHeader("X-User-ID")String userId,@PathVariable Long productId){
        boolean deleted=cartService.deleteItemFromCart(userId,productId);
        return deleted?ResponseEntity.status(HttpStatus.NO_CONTENT).build()
                :ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getProducts(@RequestHeader("X-User-ID")String userId){
        List<CartItem>cartItemList=cartService.fetchAllProducts(userId);
        if(cartItemList.isEmpty()||cartItemList==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(cartItemList);
    }


}
