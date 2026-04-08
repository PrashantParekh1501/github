package com.example.FoodFlow.Scalable.Food.Delivery.Backend.System.model;

import com.example.FoodFlow.Scalable.Food.Delivery.Backend.System.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.time.LocalTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@FieldDefaults(level =  AccessLevel.PRIVATE)
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    double totalamount;

    double tax;

    double discount;

    @Enumerated(value = EnumType.STRING)
    OrderStatus orderStatus;

    @CreationTimestamp
    LocalDateTime ordertime;

    LocalTime deliverytime;
}
