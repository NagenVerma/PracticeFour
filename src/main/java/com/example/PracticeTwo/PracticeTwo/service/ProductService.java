package com.example.PracticeTwo.PracticeTwo.service;

import com.example.PracticeTwo.PracticeTwo.Controller.UeserController;
import com.example.PracticeTwo.PracticeTwo.Entity.ProductEntity;
import com.example.PracticeTwo.PracticeTwo.Entity.UserEntity;
import com.example.PracticeTwo.PracticeTwo.Repo.ProductRepo;
import com.example.PracticeTwo.PracticeTwo.Repo.UserRepository;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

//
//import com.example.PracticeTwo.PracticeTwo.Entity.ProductEntity;
//import com.example.PracticeTwo.PracticeTwo.Entity.UserEntity;
//import com.example.PracticeTwo.PracticeTwo.Repo.ProductRepo;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class ProductService {
//
//    @Autowired
//    private ProductRepo productRepo;
//
//    @Autowired
//    private UserService userService;
//
//    //gets
//    public List<ProductEntity> getAllProduct(String username){
//        List<UserEntity> userEntity =  userService.findByName(username);
//        List<ProductEntity> productEntity =  userEntity.get(0).getList();
//        return productEntity;
//    }
//
//
//    //post
//    public ProductEntity addInToCart(ProductEntity productEntity, String user) {
//        UserEntity userEntity = (UserEntity) userService.findByName(user);
//        ProductEntity save = productRepo.save(productEntity);
//        userEntity.getList().add(save);
//        return save;
//    }
//
//    //delete
//    public void deleteProduct(String username){
//        UserEntity userEntity = (UserEntity) userService.findByName(username);
//        ProductEntity productEntity = (ProductEntity) userEntity.getList();
//        productRepo.delete(productEntity);
//    }
//
//
//
//
//}
@Service
public class ProductService {
    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private UserService userService;

    @Autowired
    private UeserController ueserController;

    public List<ProductEntity> getAllProduct(String username){
        List<UserEntity> userEntities = userService.findByName(username);
        UserEntity userEntity = userEntities.get(0);
        List<ProductEntity> productEntity = userEntity.getList();
        return productEntity;
    }


    public ProductEntity addInToCart(ProductEntity productEntity, String user) {
        List<UserEntity> userEntity =  userService.findByName(user);
        UserEntity user1 = userEntity.get(0);
        ProductEntity save = productRepo.save(productEntity);
        user1.getList().add(save);
        userService.createUser(user1);
        return save;
    }

    public void deleteProduct(String username,Long productId) {
        List<UserEntity> userEntities = userService.findByName(username);
        UserEntity user = userEntities.get(0);
        List<ProductEntity> product = user.getList();
        ProductEntity toDelete = null;
        for(ProductEntity p:product){
            if(p.getProductId().equals(productId)){
                toDelete = p;
                break;
            }
        }
        product.remove(toDelete);
        user.setList(product);
        userService.createUser(user);
        productRepo.deleteById(productId);

//        if(toDelete.getProductId().equals(productId)){
//         productRepo.deleteById(productId);
//        }
//        product.set(0,productEntity);
//        user.setList(product);
//        userService.createUser(user);
    }

//    public void deleteProduct(String username, Long productId) {
//        List<UserEntity> users = userService.findByName(username);
//        if (users.isEmpty()) {
//            throw new RuntimeException("User not found: " + username);
//        }
//        UserEntity user = users.get(0);
//        List<ProductEntity> products = user.getList();
//
//        // find product inside user list
//        ProductEntity toDelete = null;
//        for (ProductEntity p : products) {
//            if (p.getProductId().equals(productId)) {
//                toDelete = p;
//                break;
//            }
//        }
//
//        if (toDelete != null) {
//            // remove from user’s list
//            products.remove(toDelete);
//            user.setList(products);
//            userService.createUser(user);
//
//            // delete from product collection
//            productRepo.deleteById(productId);
//        } else {
//            throw new RuntimeException("Product not found for user: " + username + " with id " + productId);
//        }
//    }
//


}