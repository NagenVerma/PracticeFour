package com.example.PracticeTwo.PracticeTwo.Controller;

import com.example.PracticeTwo.PracticeTwo.Entity.ProductEntity;
import com.example.PracticeTwo.PracticeTwo.Entity.UserEntity;
import com.example.PracticeTwo.PracticeTwo.service.ProductService;
import com.example.PracticeTwo.PracticeTwo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private UserService userService;

    @GetMapping("/username/{username}")
    public List<ProductEntity> getProducts(@PathVariable String username){
//        UserEntity userEntity = (UserEntity) userService.findByName(username);
//        ProductEntity productEntity = (ProductEntity) userEntity.getList();
        return  productService.getAllProduct(username);
    }

    @PostMapping("/username/{username}")
    public void addToCart(@PathVariable String username,@RequestBody ProductEntity productEntit) {
       // ProductEntity productEntity =
                productService.addInToCart(productEntit,username);

    }

    @DeleteMapping("/username/{username}/id/{productId}")
    public void deleteProduct(@PathVariable String username,@PathVariable Long productId){
        productService.deleteProduct(username,productId);
    }
}
