package com.fooddelivery.service;

import com.fooddelivery.dao.FoodDeliveryDAO;
import com.fooddelivery.daoimpl.FoodDeliveryDAOImpl;
import com.fooddelivery.entity.Order;
import com.fooddelivery.entity.Restaurant;
import com.fooddelivery.entity.User;

import java.time.LocalDateTime;
import java.util.List;

public class FoodDeliveryService {

    private FoodDeliveryDAO dao = new FoodDeliveryDAOImpl();

    // USERS
    public void addUser(String name) {
        User u = new User();
        u.setName(name);
        dao.addUser(u);
    }
    public List<User> getAllUsers() { return dao.getAllUsers(); }
    public User getUserById(int id) { return dao.getUserById(id); }

    // RESTAURANTS
    public void addRestaurant(String name) {
        Restaurant r = new Restaurant();
        r.setName(name);
        dao.addRestaurant(r);
    }
    public List<Restaurant> getAllRestaurants() { return dao.getAllRestaurants(); }
    public Restaurant getRestaurantById(int id) { return dao.getRestaurantById(id); }

    // ORDERS
    public void placeOrder(User user, Restaurant restaurant, String foodItem, double price) {
        Order o = new Order();
        o.setUser(user);
        o.setRestaurant(restaurant);
        o.setFoodItem(foodItem);
        o.setPrice(price);
        o.setOrderTime(LocalDateTime.now());
        dao.addOrder(o);
    }

    public List<Order> getOrdersByUser(int userId) { return dao.getOrdersByUser(userId); }

    public List<Order> getOrdersByRestaurant(int restaurantId) { return dao.getOrdersByRestaurant(restaurantId); }

    public double calculateTotalBill(int userId) {
        List<Order> orders = getOrdersByUser(userId);
        return orders.stream().mapToDouble(Order::getPrice).sum();
    }
}