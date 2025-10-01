package com.example.PracticeTwo.PracticeTwo.Controller;

import com.example.PracticeTwo.PracticeTwo.Entity.UserEntity;
import com.example.PracticeTwo.PracticeTwo.Repo.ProductRepo;
import com.example.PracticeTwo.PracticeTwo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UeserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public List<UserEntity> getUser(){
        return userService.getAllUsers();
    }

    @GetMapping("id/{username}")
    public List<UserEntity> getUserById(@PathVariable String username){
        return userService.findByName(username);
    }

    @PostMapping
    public void saveThedata(@RequestBody UserEntity userEntity){
        userService.createUser(userEntity);
    }
    @DeleteMapping("/id/{myId}")
    public void deleteUser(@PathVariable Long myId) {
        userService.deleteUser(myId);
    }
    @PutMapping("/id/{myId}")
    public UserEntity updateUserDetails(@PathVariable Long myId,@RequestBody UserEntity newUserEntity){
        Optional<UserEntity> userEntity = userService.getById(myId);
        UserEntity user = userEntity.get();
        if(userEntity.isPresent()){
           // UserEntity user = userEntity.get();
            user.setUsername(user.getUsername()!=null && !user.getUsername().contains("")?newUserEntity.getUsername():user.getUsername());
            user.setEmail(user.getEmail()!=null && !user.getEmail().contains("")?newUserEntity.getEmail():user.getEmail());
            userService.createUser(user);
        }
        return user;

    }


}
