package com.example.FoodFlow.Scalable.Food.Delivery.Backend.System.model;

import com.example.FoodFlow.Scalable.Food.Delivery.Backend.System.enums.Category;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Menuitem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

     @Column(nullable = false)
      String dishname;

     @Column
      int price;

     @Column(nullable = false)
     double rating;

     @Column(nullable = false)
     String review;

     @Enumerated(EnumType.STRING)
     Category category;
}
