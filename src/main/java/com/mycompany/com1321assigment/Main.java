/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.com1321assigment;

/**
 *
 * @author vunene
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter (1) to launch menu or any other key to exit");
        Scanner scanner = new Scanner(System.in);
        String start = scanner.nextLine();

        if (start.equals("1")) {
            Products app = new Products();
            app.DisplayMenu();
        } else {
            System.out.println("Application closed.");
        }
    }
}
