/*
 * Name: Rajveer Singh Brar
 * Date: July 24, 2026
 * Description: Main program for a small retail store system.
 * Allows users to create, edit, delete and display products.
 */

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;


public class RetailStore {

    private static ArrayList<Product> products = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);


    public static void main(String[] args) {

        int choice;

        do {

            displayMenu();

            choice = getIntInput("Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        createProduct();
                        break;

                    case 2:
                        createPerishableProduct();
                        break;

                    case 3:
                        editProduct();
                        break;

                    case 4:
                        deleteProduct();
                        break;

                    case 5:
                        displayProduct();
                        break;

                    case 6:
                        displayAllProducts();
                        break;

                    case 7:
                        System.out.println("Program ended.");
                        break;

                    default:
                        System.out.println("Invalid option.");

                }

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
            }


        } while (choice != 7);


        input.close();
    }



    // Display menu
    public static void displayMenu() {

        System.out.println("\n===== Retail Store Menu =====");
        System.out.println("1) Create Product");
        System.out.println("2) Create Perishable Product");
        System.out.println("3) Edit Product by SKU");
        System.out.println("4) Delete Product by SKU");
        System.out.println("5) Display Product by SKU");
        System.out.println("6) Display All Products");
        System.out.println("7) Exit");
    }



    // Create normal product
    public static void createProduct() {


        String sku = getStringInput("Enter SKU (8+ digits): ");
        String name = getStringInput("Enter product name: ");

        double cost = getDoubleInput("Enter unit cost: ");
        double price = getDoubleInput("Enter sale price: ");

        int quantity = getIntInput("Enter quantity on hand: ");
        int needed = getIntInput("Enter quantity needed: ");

        String notes = getStringInput("Enter special instructions: ");


        Product product = new Product(
                sku,
                name,
                cost,
                price,
                quantity,
                needed,
                notes
        );


        products.add(product);

        System.out.println("Product created successfully.");
    }



    // Create perishable product
    public static void createPerishableProduct() {


        String sku = getStringInput("Enter SKU (8+ digits): ");

        String name = getStringInput("Enter product name: ");

        double cost = getDoubleInput("Enter unit cost: ");

        double price = getDoubleInput("Enter sale price: ");

        int quantity = getIntInput("Enter quantity on hand: ");

        int needed = getIntInput("Enter quantity needed: ");

        String notes = getStringInput("Enter special instructions: ");


        String date = getStringInput(
                "Enter expiry date (YYYY-MM-DD): ");


        LocalDate expiry = LocalDate.parse(date);


        PerishableProduct product =
                new PerishableProduct(
                        sku,
                        name,
                        cost,
                        price,
                        quantity,
                        needed,
                        notes,
                        expiry
                );


        products.add(product);


        System.out.println(
                "Perishable product created successfully.");
    }



    // Find product by SKU
    public static Product findProduct(String sku) {


        for (Product product : products) {

            if (product.getSku().equals(sku)) {

                return product;
            }
        }


        return null;
    }



    // Edit product
    public static void editProduct() {


        String sku = getStringInput(
                "Enter SKU of product to edit: ");


        Product product = findProduct(sku);


        if (product == null) {

            System.out.println("Product not found.");

            return;
        }


        product.setProductName(
                getStringInput("Enter new product name: "));


        product.setUnitCost(
                getDoubleInput("Enter new unit cost: "));


        product.setSalePrice(
                getDoubleInput("Enter new sale price: "));


        product.setQuantityOnHand(
                getIntInput("Enter new quantity: "));


        product.setQuantityNeeded(
                getIntInput("Enter new quantity needed: "));


        product.setSpecialInstructions(
                getStringInput("Enter new instructions: "));


        System.out.println(
                "Product updated successfully.");
    }



    // Delete product
    public static void deleteProduct() {


        String sku = getStringInput(
                "Enter SKU of product to delete: ");


        Product product = findProduct(sku);


        if (product != null) {

            products.remove(product);

            System.out.println(
                    "Product deleted.");

        } else {

            System.out.println(
                    "Product not found.");
        }
    }



    // Display one product
    public static void displayProduct() {


        String sku = getStringInput(
                "Enter SKU: ");


        Product product = findProduct(sku);


        if (product != null) {

            System.out.println(product);

        } else {

            System.out.println(
                    "Product not found.");
        }
    }



    // Display all products
    public static void displayAllProducts() {


        if (products.isEmpty()) {

            System.out.println(
                    "No products available.");

            return;
        }


        for (Product product : products) {

            System.out.println(
                    "\n----------------");

            System.out.println(product);
        }
    }



    // Input methods

    public static String getStringInput(String message) {

        System.out.print(message);

        return input.nextLine();
    }


    public static int getIntInput(String message) {

        System.out.print(message);

        return Integer.parseInt(input.nextLine().trim());
}


    public static double getDoubleInput(String message) {

        System.out.print(message);

        return Double.parseDouble(input.nextLine().trim());
    }
}
   