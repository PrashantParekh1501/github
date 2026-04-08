package com.example.FoodFlow.Scalable.Food.Delivery.Backend.System.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(length = 6)
    String pincode;

    @Column(nullable = false)
    String street;

    @Column
    String landmark;

    @Column(length = 10)
    String houseno;

    @Column(nullable = false)
    String city;

    @Column(nullable = false)
    String state;

    //receiver details
    @Column(nullable = false)
    String receivername;

    @Column(length = 10)
    String receivercontact;
}
