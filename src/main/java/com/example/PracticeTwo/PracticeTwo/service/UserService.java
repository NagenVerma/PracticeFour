package com.example.PracticeTwo.PracticeTwo.service;

import com.example.PracticeTwo.PracticeTwo.Entity.UserEntity;
import com.example.PracticeTwo.PracticeTwo.Repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    //get
    public List<UserEntity> getAllUsers(){
        return userRepository.findAll();
    }

    public Optional<UserEntity> getById(Long id){
        return userRepository.findById(id);
    }

    //post
    public void createUser(UserEntity userEntity){
        userRepository.save(userEntity);
    }
    //deletebyid
    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }

    //getByname
    public List<UserEntity> findByName(String usrname) {
        List<UserEntity> findUser = userRepository.findAll();
        List<UserEntity> find = new ArrayList<>();
        for(UserEntity search:findUser) {
            if(search.getUsername() != null && search.getUsername().toLowerCase().contains(usrname.toLowerCase())){
                find.add(search);
            }

        }
        return find;
    }

}
