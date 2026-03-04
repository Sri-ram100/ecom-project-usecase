package ecom_proj;

import java.util.*;

public class product {
	

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        ArrayList<String> products = new ArrayList<>();      
	        HashMap<String, Integer> cart = new HashMap<>();     

	        while (true) {

	            System.out.println("\n=== MENU ===");
	            System.out.println("1. Add Product");
	            System.out.println("2. Display Products");
	            System.out.println("3. Add to Cart");
	            System.out.println("4. Display Cart");
	            System.out.println("5. Checkout");
	            System.out.println("6. Exit");
	            System.out.print("Choose option: ");

	            int ch = sc.nextInt();
	            sc.nextLine(); 

	            switch (ch) {

	                case 1: 
	                    System.out.print("Enter product name: ");
	                    String p = sc.nextLine();

	                    products.add(p);
	                    System.out.println("Product added!");
	                    break;

	                case 2: 
	                    System.out.println("\n--- PRODUCTS ---");
	                    if (products.isEmpty()) {
	                        System.out.println("No products.");
	                    } else {
	                        for (int i = 0; i < products.size(); i++) {
	                            System.out.println((i + 1) + ". " + products.get(i));
	                        }
	                    }
	                    break;

	                case 3: 
	                    System.out.print("Enter product name to add to cart: ");
	                    String prod = sc.nextLine();

	                    if (!products.contains(prod)) {
	                        System.out.println("Product not found in catalog!");
	                        break;
	                    }

	                    cart.put(prod, cart.getOrDefault(prod, 0) + 1);
	                    System.out.println("Added to cart!");
	                    break;

	                case 4: 
	                    System.out.println("\n--- CART ---");
	                    if (cart.isEmpty()) {
	                        System.out.println("Cart is empty.");
	                    } else {
	                        for (String key : cart.keySet()) {
	                            System.out.println(key + " - Qty: " + cart.get(key));
	                        }
	                    }
	                    break;

	                case 5: 
	                    System.out.println("\n=== CHECKOUT ===");
	                    if (cart.isEmpty()) {
	                        System.out.println("Cart is empty.");
	                    } else {
	                        for (String key : cart.keySet()) {
	                            System.out.println(key + " - Qty: " + cart.get(key));
	                        }
	                        System.out.println("Order placed!");
	                        cart.clear();
	                    }
	                    break;

	                case 6:
	                    System.out.println("Exiting...");
	                    return;

	                default:
	                    System.out.println("Invalid choice");
	            }
	        }
	    }
	}



