/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bankingprogram;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class BANKINGPROGRAM {
    static Scanner scanner = new Scanner(System.in);// to accept user input

    public static void main(String[] args) {
        
        
        double balance = 0;
        
        boolean isRunning = true; // means continue running this program while its true
        int choice;
        //DISPLAY MENU
        
        while(isRunning){
            System.out.println("***************");
        System.out.println("BANKING PROGRAM");
        System.out.println("***************");
        
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        
        //GET AND PROCESS USERS CHOICE
        System.out.print("Enter your choice (1-4): ");
        choice = scanner.nextInt();
        
        switch(choice){
            case 1 -> showBalance(balance);
            case 2 -> balance = balance + deposit();
            case 3 -> balance = balance - withdraw(balance);
            case 4 -> isRunning = false;
            default -> System.out.println("INVALID CHOICE");
        }
        }
        System.out.println("THANK YOU HAVE A NICE DAY!");
        
        //showBalance()
        //deposit()
        //withdraw()
        //EXIT MESSAGE
        
        scanner.close();
    }
    static void showBalance(double balance){
        System.out.printf("$%.2f\n", balance);
        //Scanner scanner = new Scanner();
    }
    static double deposit(){
        double amount;
        
        System.out.print("Enter the amount to be deposited: ");
        amount = scanner.nextDouble();
        
        if(amount < 0){
            System.out.print("Amount cant be negative");
            return 0;
        }
        else{
             return amount;
        }             
    }
    static double withdraw(double balance){
        
        double amount;
        System.out.println("Enter amount to be withdrawn");
        amount = scanner.nextDouble();
        
        if(amount > balance){
            System.out.println("Insufficient funds");
            return 0;
        }
        else if(amount < 0){
            System.out.println("Amount cant be negative");
            return 0;
        }
        else{
           return amount; 
        }
        
    }
}
