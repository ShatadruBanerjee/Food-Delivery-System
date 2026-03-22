package com.fooddelivery.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="Orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String foodItem;
    private double price;
    private LocalDateTime orderTime;

    @ManyToOne
    private User user;

    @ManyToOne
    private Restaurant restaurant;

    // Getters & Setters
    public int getId() { 
    	return id; 
    }
    public void setId(int id) { 
    	this.id = id; 
    }
    public String getFoodItem() { 
    	return foodItem; 
    }
    public void setFoodItem(String foodItem) { 
    	this.foodItem = foodItem; 
    }
    public double getPrice() { 
    	return price; 
    }
    public void setPrice(double price) { 
    	this.price = price; 
    }
    public LocalDateTime getOrderTime() { 
    	return orderTime; 
    }
    public void setOrderTime(LocalDateTime orderTime) { 
    	this.orderTime = orderTime; 
    }
    public User getUser() { 
    	return user; 
    }
    public void setUser(User user) { 
    	this.user = user; 
    }
    public Restaurant getRestaurant() { 
    	return restaurant; 
    }
    public void setRestaurant(Restaurant restaurant) { 
    	this.restaurant = restaurant; 
    }
}