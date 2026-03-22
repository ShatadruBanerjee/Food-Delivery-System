package com.fooddelivery.daoimpl;

import com.fooddelivery.entity.Order;
import com.fooddelivery.entity.Restaurant;
import com.fooddelivery.entity.User;
import com.fooddelivery.util.JPAUtil;
import com.fooddelivery.dao.FoodDeliveryDAO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class FoodDeliveryDAOImpl implements FoodDeliveryDAO {

    // User
    @Override
    public void addUser(User user) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(user);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<User> getAllUsers() {
        EntityManager em = JPAUtil.getEntityManager();
        TypedQuery<User> q = em.createQuery("SELECT u FROM User u", User.class);
        List<User> list = q.getResultList();
        em.close();
        return list;
    }

    @Override
    public User getUserById(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        User u = em.find(User.class, id);
        em.close();
        return u;
    }

    // Restaurant
    @Override
    public void addRestaurant(Restaurant restaurant) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(restaurant);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        EntityManager em = JPAUtil.getEntityManager();
        TypedQuery<Restaurant> q = em.createQuery("SELECT r FROM Restaurant r", Restaurant.class);
        List<Restaurant> list = q.getResultList();
        em.close();
        return list;
    }

    @Override
    public Restaurant getRestaurantById(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        Restaurant r = em.find(Restaurant.class, id);
        em.close();
        return r;
    }

    // Order
    @Override
    public void addOrder(Order order) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(order);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<Order> getOrdersByUser(int userId) {
        EntityManager em = JPAUtil.getEntityManager();
        TypedQuery<Order> q = em.createQuery("SELECT o FROM Order o WHERE o.user.id = :uid", Order.class);
        q.setParameter("uid", userId);
        List<Order> list = q.getResultList();
        em.close();
        return list;
    }

    @Override
    public List<Order> getOrdersByRestaurant(int restaurantId) {
        EntityManager em = JPAUtil.getEntityManager();
        TypedQuery<Order> q = em.createQuery("SELECT o FROM Order o WHERE o.restaurant.id = :rid", Order.class);
        q.setParameter("rid", restaurantId);
        List<Order> list = q.getResultList();
        em.close();
        return list;
    }
}