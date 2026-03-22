package com.fooddelivery.dao;

import com.fooddelivery.entity.Order;
import com.fooddelivery.entity.Restaurant;
import com.fooddelivery.entity.User;
import java.util.List;

public interface FoodDeliveryDAO {

    // Users
    void addUser(User user);
    List<User> getAllUsers();
    User getUserById(int id);

    // Restaurants
    void addRestaurant(Restaurant restaurant);
    List<Restaurant> getAllRestaurants();
    Restaurant getRestaurantById(int id);

    // Orders
    void addOrder(Order order);
    List<Order> getOrdersByUser(int userId);
    List<Order> getOrdersByRestaurant(int restaurantId);
}