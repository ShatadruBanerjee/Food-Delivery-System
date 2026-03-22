package com.fooddelivery;

import com.fooddelivery.entity.Order;
import com.fooddelivery.entity.Restaurant;
import com.fooddelivery.entity.User;
import com.fooddelivery.service.FoodDeliveryService;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FoodDeliveryService service = new FoodDeliveryService();

        while (true) {
            System.out.println("\n--- Food Delivery System ---");
            System.out.println("1. Add User");
            System.out.println("2. Add Restaurant");
            System.out.println("3. Place Order");
            System.out.println("4. Track Orders by User");
            System.out.println("5. Fetch Orders by Restaurant");
            System.out.println("6. Calculate Total Bill");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter User Name: ");
                    String userName = sc.nextLine();
                    service.addUser(userName);
                    System.out.println("User added.");
                    break;

                case 2:
                    System.out.print("Enter Restaurant Name: ");
                    String resName = sc.nextLine();
                    service.addRestaurant(resName);
                    System.out.println("Restaurant added.");
                    break;

                case 3:
                    List<User> users = service.getAllUsers();
                    users.forEach(u -> System.out.println(u.getId() + ". " + u.getName()));
                    System.out.print("Enter User ID: ");
                    int uid = sc.nextInt();
                    User user = service.getUserById(uid);

                    List<Restaurant> restaurants = service.getAllRestaurants();
                    restaurants.forEach(r -> System.out.println(r.getId() + ". " + r.getName()));
                    System.out.print("Enter Restaurant ID: ");
                    int rid = sc.nextInt();
                    Restaurant restaurant = service.getRestaurantById(rid);

                    sc.nextLine();
                    System.out.print("Enter Food Item: ");
                    String food = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    service.placeOrder(user, restaurant, food, price);
                    System.out.println("Order placed.");
                    break;

                case 4:
                    System.out.print("Enter User ID: ");
                    int uId = sc.nextInt();
                    List<Order> userOrders = service.getOrdersByUser(uId);
                    if (userOrders.isEmpty()) System.out.println("No orders found.");
                    else userOrders.forEach(o -> System.out.println(
                            o.getFoodItem() + " from " + o.getRestaurant().getName() + " at " + o.getOrderTime()
                    ));
                    break;

                case 5:
                    System.out.print("Enter Restaurant ID: ");
                    int rId = sc.nextInt();
                    List<Order> resOrders = service.getOrdersByRestaurant(rId);
                    if (resOrders.isEmpty()) System.out.println("No orders found.");
                    else resOrders.forEach(o -> System.out.println(
                            o.getFoodItem() + " by " + o.getUser().getName() + " at " + o.getOrderTime() + " - Price: " + o.getPrice()
                    ));
                    break;

                case 6:
                    System.out.print("Enter User ID: ");
                    int id = sc.nextInt();
                    double total = service.calculateTotalBill(id);
                    System.out.println("Total Bill: " + total);
                    break;

                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}