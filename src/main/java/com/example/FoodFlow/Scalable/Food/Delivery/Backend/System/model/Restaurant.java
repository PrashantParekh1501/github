package com.example.FoodFlow.Scalable.Food.Delivery.Backend.System.model;

import com.example.FoodFlow.Scalable.Food.Delivery.Backend.System.enums.Category;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "restaurant")
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(nullable = false,name = "restaurant_name")
    String name;

    @Enumerated(EnumType.STRING)
    Category category;

    @Column(nullable = false)
    String address;

    @Column
    double rating;

    @Column(nullable = false)
    List<String> reviews;
}
