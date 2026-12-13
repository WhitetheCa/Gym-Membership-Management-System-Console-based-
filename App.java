/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.app;

/**
 *
 * @author Clark
 */
import java.util.Scanner; 

public class App { 

    public static void main(String[] args) { 
        // GYM MEMBERSHIP SYSTEM 
        // variable 
        int members = 0; 
        
        int[] age = new int[100]; 
        String[] contactNumber = new String[100]; 
        String[] name = new String[100]; 
        String[] plan = new String[100]; 
        
        double[] prices = new double[100]; 
        double[] price = {150, 1200, 3000, 10000}; 
        
        int choiceInt; 
        String choiceString; 
        boolean isRunning = true;
        
        Scanner scanner = new Scanner(System.in); 

        // MENU 
        while (isRunning) { // WHILE LOOP FOR MENU 
            if (members >= name.length) { // members maximum checker 
                System.out.println("Maximum members reached!"); 
                break; 
            } 

            System.out.println(""" 
                        ============================================ 
                             GYM MEMBERSHIP MANAGEMENT SYSTEM 
                        ============================================ 
                        """); 
            
            // MEMBER INFORMATION 
            // NAME CHECKER 
            while (true) { 
                System.out.print("Enter member name: "); 
                name[members] = scanner.nextLine().trim(); 
                if (name[members].isEmpty()) { 
                    System.out.println("Name is required. Please try again."); 
                } else if (!name[members].matches("[a-zA-Z ]+")) { 
                    System.out.println("Invalid name. Letters only."); 
                } else { 
                    break; 
                } 
            } 

            // AGE CHECKER 
            while (true) { 
                System.out.print("Enter age: "); 
                String ageInput = scanner.nextLine().trim(); 

                try { 
                    age[members] = Integer.parseInt(ageInput); 

                    if (age[members] <= 0) { 
                        System.out.println("Age must be greater than 0."); 
                    } else if (age[members] > 120) { 
                        System.out.println("Invalid age. Maximum age is 120."); 
                    } else { 
                        break; 
                    } 
                } catch (NumberFormatException e) { 
                    System.out.println("Invalid age. Please enter a whole number."); 
                } 
            } 
            
            // CONTACT NUMBER CHECKER 
            while (true) { 
                System.out.print("Enter contact number: "); 
                contactNumber[members] = scanner.nextLine().trim(); 
                if (contactNumber[members].isEmpty()) { 
                    System.out.println("Contact number is required."); 
                } else if (!contactNumber[members].matches("09[0-9]{9}")) { 
                    System.out.println("Invalid contact number. Use 11 digits starting with 09."); 
                } else { 
                    break; 
                } 
            } 

            // MEMBERSHIP PLAN 
              boolean validPlan = false; 
              while (!validPlan) { 
                System.out.println("\nSELECT MEMBERSHIP PLAN"); 
                System.out.printf("[1] Day Pass - PHP %,.2f%n", price[0]); 
                System.out.printf("[2] Monthly - PHP %,.2f%n", price[1]); 
                System.out.printf("[3] Quarterly - PHP %,.2f%n", price[2]); 
                System.out.printf("[4] Annual - PHP %,.2f%n", price[3]); 
                System.out.print("\nChoose a plan: "); 
                String planInput = scanner.nextLine().trim(); 

                try { 
                    choiceInt = Integer.parseInt(planInput); 
                    
                    switch (choiceInt) { 
                        case 1 -> { 
                            prices[members] = price[0]; 
                            plan[members] = "Day Pass"; 
                            validPlan = true; 
                        } 
                        case 2 -> { 
                            prices[members] = price[1]; 
                            plan[members] = "Monthly"; 
                            validPlan = true; 
                        } 
                        case 3 -> { 
                            prices[members] = price[2]; 
                            plan[members] = "Quarterly"; 
                            validPlan = true; 
                        } 
                        case 4 -> { 
                            prices[members] = price[3]; 
                            plan[members] = "Annual"; 
                            validPlan = true; 
                        } 

                        default -> 
                            System.out.println( 
                                    "Invalid membership plan! Choose 1-4 only." 
                            ); 
                    } 
                } catch (NumberFormatException e) { 
                    System.out.println("Invalid input! Please enter a number."); 
                } 
            } 
              
            // PAYMENT
            System.out.print("Has the member paid? (Y/N): ");
            choiceString = scanner.nextLine().trim().toLowerCase();

            while (!choiceString.equals("y") && !choiceString.equals("n")) {
                System.out.println("Invalid input! Please enter Y or N.");
                System.out.print("Has the member paid? (Y/N): ");
                choiceString = scanner.nextLine().trim().toLowerCase();
            }

            // STUDENT DISCOUNT
            double discount = 0;

            System.out.print("Are you a student? (Y/N): ");
            String studentDiscount = scanner.nextLine().trim().toLowerCase();

            while (!studentDiscount.equals("y") && !studentDiscount.equals("n")) {
                System.out.println("Invalid input! Please enter Y or N.");
                System.out.print("Are you a student? (Y/N): ");
                studentDiscount = scanner.nextLine().trim().toLowerCase();
            }

            if (studentDiscount.equals("y")) {
                discount = prices[members] * 0.20;
            }

            // TOTAL FEE AFTER DISCOUNT
            double discountedPrice = prices[members] - discount;

            // BALANCE
            double balance;

            if (choiceString.equals("y")) {
                balance = 0;
            } else {
                balance = discountedPrice;
            }

            // PAYMENT STATUS
            String paymentStatus;

            if (choiceString.equals("y")) {
                paymentStatus = "PAID";
            } else {
                paymentStatus = "UNPAID";
            }

            // MEMBER SUMMARY 
            System.out.printf(""" 
                        ---------- MEMBER SUMMARY ---------- 
                        Name: %s 
                        Age: %d 
                        Contact: %s 
                        Plan: %s 
                        Membership Fee: PHP %,.2f 
                        Student Discount (20%%): PHP %,.2f 
                        Total Fee: PHP %,.2f 
                        Balance: PHP %,.2f 
                        Payment Status: %s 
                        ------------------------------------ 
                        """,name[members],age[members],contactNumber[members],plan[members],prices[members],discount,discountedPrice,balance,paymentStatus); 

  
            // INCREMENT MEMBER COUNT 
            members++; 
            
            // ADD ANOTHER MEMBER 
            System.out.print("\nRegister another member? (Y/N): ");
            choiceString = scanner.nextLine().toLowerCase(); 
            if (!choiceString.equals("y")) { 
                isRunning = false; 
            } 

        } 

        // DISPLAY ALL REGISTERED MEMBERS 

        System.out.println("\n============================================"); 
        System.out.println("             ALL GYM MEMBERS"); 
        System.out.println("============================================"); 

        for (int i = 0; i < members; i++) { 
            System.out.printf(""" 
                        Member #%d 
                        Name: %s 
                        Age: %d 
                        Contact: %s 
                        Plan: %s 
                        Membership Fee: PHP %,.2f 
                        %n""", i + 1, name[i], age[i], contactNumber[i], plan[i], prices[i]); 
        }
        System.out.println("\nTotal Registered Members: " + members); 
        scanner.close(); 
    } 

} 
