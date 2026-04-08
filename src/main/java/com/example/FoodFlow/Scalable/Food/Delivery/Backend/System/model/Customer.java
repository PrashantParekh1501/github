package com.example.FoodFlow.Scalable.Food.Delivery.Backend.System.model;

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
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer-id")
     long id;

    @Column(nullable = false)
    String name;

    @Column(length = 10,nullable = false)
     String num;

    @Column(unique = true)
    String email;

    @Column(nullable = false)
    String password;

}
