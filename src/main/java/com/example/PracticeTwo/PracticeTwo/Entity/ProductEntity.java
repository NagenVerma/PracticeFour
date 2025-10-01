package com.example.PracticeTwo.PracticeTwo.Entity;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Setter
@Getter
@Document(collection = "products")
public class ProductEntity {

    @Id
    private Long productId;
    @NonNull
    private String productTitle;
    @NonNull
    private String productContent;

}
