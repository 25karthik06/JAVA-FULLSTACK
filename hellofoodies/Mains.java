package hellofoodies;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class FoodItem {
     String name;
     double price;

    FoodItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    abstract double calculatePrice();
    abstract String getCategory();
}

class VegFood extends FoodItem {
    VegFood(String name, double price) {
        super(name, price);
    }

    double calculatePrice() {
        return price;
    }

    String getCategory() {
        return "Veg";
    }
}

class NonVegFood extends FoodItem {
    NonVegFood(String name, double price) {
        super(name, price);
    }

    double calculatePrice() {
        return price + (price * 0.10); // 10% tax
    }

    String getCategory() {
        return "Non-Veg";
    }
}

public class Mains {
    public static void main(String[] args) {
        List<FoodItem> menu = new ArrayList<>();
        menu.add(new VegFood("Paneer Butter Masala", 250));
        menu.add(new VegFood("Veg Biryani", 200));
        menu.add(new VegFood("Dal Makhani", 180));
        menu.add(new NonVegFood("Chicken Biryani", 300));
        menu.add(new NonVegFood("Mutton Biryani", 400));
        menu.add(new NonVegFood("Fish Fry", 350));

        Scanner scanner = new Scanner(System.in);
        List<FoodItem> order = new ArrayList<>();

        System.out.println("Menu:");
        for (int i = 0; i < menu.size(); i++) {
            FoodItem item = menu.get(i);
            System.out.println((i + 1) + ". " + item.name + " - " + item.price + " (" + item.getCategory() + ")");
        }
        System.out.println("Enter the item number to order (0 to finish):");
        while (true) {

            int choice = scanner.nextInt();
            if (choice == 0) {
                break;
            }
            if (choice > 0 && choice <= menu.size()) {
                order.add(menu.get(choice - 1));
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        double totalPrice = 0;
        double vegTotal = 0;
        double nonVegTotal = 0;

        System.out.println("Your Order:");
        for (FoodItem item : order) {
            System.out.println(item.name + " - " + item.calculatePrice() + " (" + item.getCategory() + ")");
            totalPrice += item.calculatePrice();
            if (item.getCategory().equals("Veg")) {
                vegTotal += item.calculatePrice();
            } else {
                nonVegTotal += item.calculatePrice();
            }
        }

        double tax = nonVegTotal * 0.18; // 18% tax on non-veg items
        totalPrice += tax;

        System.out.println("Veg Total: " + vegTotal);
        System.out.println("Non-Veg Total: " + nonVegTotal);
        System.out.println("Tax (18% on Non-Veg): " + tax);
        System.out.println("Total Price: " + totalPrice);
    }
}

