/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.com1321assigment;


import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Vunene Mhlanga
 */
    


public class Products {
    private ArrayList<ReportData> productList = new ArrayList<ReportData>();
    private Scanner scanner = new Scanner(System.in);

    public void DisplayMenu() {
        int choice;
        do {
            System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new product.");
            System.out.println("(2) Search for a product.");
            System.out.println("(3) Update a product.");
            System.out.println("(4) Delete a product.");
            System.out.println("(5) Print report.");
            System.out.println("(6) Exit Application.");
            System.out.print("Enter selection >> ");
            
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                CaptureProduct();
            } else if (choice == 2) {
                SearchProduct();
            } else if (choice == 3) {
                UpdateProduct();
            } else if (choice == 4) {
                DeleteProduct();
            } else if (choice == 5) {
                PrintReport();
            } else if (choice == 6) {
                ExitApplication();
                break;
            } else {
                System.out.println("Invalid selection. Try again.\n");
            }

            System.out.print("Enter (1) to launch menu or any other key to exit: ");
            String continueKey = scanner.nextLine();
            if (!continueKey.equals("1")) {
                ExitApplication();
                break;
            }
        } while (true);
    }

    public void CaptureProduct() {
        System.out.println();
        System.out.println("CAPTURE A NEW PRODUCT");
        System.out.print("Enter the product code: ");
        String code = scanner.nextLine();

        System.out.print("Enter the product name: ");
        String name = scanner.nextLine();

        System.out.println("Select the product category:");
        System.out.println("1. Desktop Computer");
        System.out.println("2. Laptop");
        System.out.println("3. Tablet");
        System.out.println("4. Printer");
        System.out.println("5. Gaming Console");
        
        int catChoice;
        String category = "";
        while (true) {
            System.out.print("Product Category >> ");
            catChoice = scanner.nextInt();
            if (catChoice == 1) {
                category = "Desktop Computer";
                break;
            } else if (catChoice == 2) {
                category = "Laptop";
                break;
            } else if (catChoice == 3) {
                category = "Tablet";
                break;
            } else if (catChoice == 4) {
                category = "Printer";
                break;
            } else if (catChoice == 5) {
                category = "Gaming Console";
                break;
            } else {
                System.out.println("Invalid product category selection. Please re-enter a valid category.");
            }
        }

        System.out.print("Indicate the product warranty. Enter (1) for 6 months or any other key for 2 years: ");
        String warrantyInput = scanner.next();
        String warranty = "";
        if (warrantyInput.equals("1")) {
            warranty = "6 months";
        } else {
            warranty = "2 years";
        }

        System.out.print("Enter the price for " + name + " >> ");
        double price = scanner.nextDouble();

        System.out.print("Enter the stock level for " + name + " >> ");
        int stock = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter the supplier for " + name + " >> ");
        String supplier = scanner.nextLine();

        SaveProduct(code, name, category, warranty, price, stock, supplier);
        System.out.println("Product details has been saved successfully!!!");
        System.out.println();
    }

    public void SaveProduct(String code, String name, String category, String warranty, double price, int stock, String supplier) {
        ReportData newProduct = new ReportData(code, name, category, warranty, price, stock, supplier);
        productList.add(newProduct);
    }

    public void SearchProduct() {
        System.out.println();
        System.out.print("Please enter the product code to search: ");
        String searchCode = scanner.nextLine();

        ReportData found = null;
        for (int i = 0; i < productList.size(); i++) {
            ReportData p = productList.get(i);
            if (p.getProductCode().equalsIgnoreCase(searchCode)) {
                found = p;
                break;
            }
        }

        if (found != null) {
            System.out.println();
            System.out.println("PRODUCT SEARCH RESULTS");
            System.out.println("PRODUCT CODE: " + found.getProductCode());
            System.out.println("PRODUCT NAME: " + found.getProductName());
            System.out.println("PRODUCT CATEGORY: " + found.getProductCategory());
            System.out.println("PRODUCT WARRANTY: " + found.getProductWarranty());
            System.out.println("PRODUCT PRICE: R " + found.getProductPrice());
            System.out.println("PRODUCT STOCK LEVELS: " + found.getProductLevel());
            System.out.println("PRODUCT SUPPLIER: " + found.getProductSupplier());
            System.out.println();
        } else {
            System.out.println("The product cannot be located. Invalid Product");
            System.out.println();
        }
    }

    public void UpdateProduct() {
        System.out.println();
        System.out.print("Please enter the product code to update: ");
        String code = scanner.nextLine();
        
        ReportData prod = null;
        for (int i = 0; i < productList.size(); i++) {
            ReportData p = productList.get(i);
            if (p.getProductCode().equalsIgnoreCase(code)) {
                prod = p;
                break;
            }
        }

        if (prod == null) {
            System.out.println("Product not found.");
            System.out.println();
            return;
        }

        System.out.print("Update the warranty? (y) Yes, (n) No: ");
        String wChoice = scanner.nextLine();
        if (wChoice.equalsIgnoreCase("y")) {
            System.out.print("Enter new warranty (1 for 6 months, other for 2 years): ");
            String wInput = scanner.nextLine();
            if (wInput.equals("1")) {
                prod.setProductWarranty("6 months");
            } else {
                prod.setProductWarranty("2 years");
            }
        }

        System.out.print("Update the product price? (y) Yes, (n) No: ");
        String pChoice = scanner.nextLine();
        if (pChoice.equalsIgnoreCase("y")) {
            System.out.print("Enter the new price for " + prod.getProductName() + " >> ");
            double newPrice = scanner.nextDouble();
            prod.setProductPrice(newPrice);
            scanner.nextLine();
        }

        System.out.print("Update the stock level? (y) Yes, (n) No: ");
        String sChoice = scanner.nextLine();
        if (sChoice.equalsIgnoreCase("y")) {
            System.out.print("Enter the new stock level >> ");
            int newStock = scanner.nextInt();
            prod.setProductLevel(newStock);
            scanner.nextLine();
        }

        System.out.println("Product details has been updated successfully!!!");
        System.out.println();
    }

    public void DeleteProduct() {
        System.out.println();
        System.out.print("Please enter the product code to be deleted: ");
        String code = scanner.nextLine();
        
        ReportData prod = null;
        int index = -1;
        for (int i = 0; i < productList.size(); i++) {
            ReportData p = productList.get(i);
            if (p.getProductCode().equalsIgnoreCase(code)) {
                prod = p;
                index = i;
                break;
            }
        }

        if (prod != null) {
            System.out.print("Are you sure you want to delete " + prod.getProductName() + "? (y/n): ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("y")) {
                productList.remove(index);
                System.out.println("Product deleted successfully.");
                System.out.println();
            }
        } else {
            System.out.println("Product not found.");
            System.out.println();
        }
    }

    public void PrintReport() {
        System.out.println();
        System.out.println("--------------------------------------------------");
        System.out.println("PRODUCT REPORT");
        System.out.println("--------------------------------------------------");
        
        if (productList.isEmpty()) {
            System.out.println("No products available.");
            System.out.println("--------------------------------------------------");
            System.out.println();
            return;
        }

        double totalValue = 0;
        for (int i = 0; i < productList.size(); i++) {
            ReportData p = productList.get(i);
            System.out.println("PRODUCT " + (i + 1));
            System.out.println("--------------------------------------------------");
            System.out.println("PRODUCT CODE >> " + p.getProductCode());
            System.out.println("PRODUCT NAME >> " + p.getProductName());
            System.out.println("PRODUCT CATEGORY >> " + p.getProductCategory());
            System.out.println("PRODUCT WARRANTY >> " + p.getProductWarranty());
            System.out.println("PRODUCT PRICE >> " + p.getProductPrice());
            System.out.println("PRODUCT LEVEL >> " + p.getProductLevel());
            System.out.println("PRODUCT SUPPLIER >> " + p.getProductSupplier());
            System.out.println("--------------------------------------------------");
            
            totalValue = totalValue + p.getProductPrice();
        }

        double averageValue = totalValue / productList.size();
        System.out.println("TOTAL PRODUCT COUNT: " + productList.size());
        System.out.println("TOTAL PRODUCT VALUE: R " + totalValue);
        System.out.println("AVERAGE PRODUCT VALUE: R " + Math.round(averageValue));
        System.out.println("--------------------------------------------------");
        System.out.println();
    }

    public void ExitApplication() {
        System.out.println("Exiting application. Goodbye!");
        System.exit(0);
    }

   
}
