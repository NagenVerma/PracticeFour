package com.example.PracticeTwo.PracticeTwo.Entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Document(collection = "user")
public class UserEntity {
    @Id
    private Long id;
    @Indexed(unique = true)
    private String username;
    private String email;
    @DBRef
    private List<ProductEntity> list = new ArrayList<>();
}
