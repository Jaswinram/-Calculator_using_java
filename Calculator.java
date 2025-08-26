/**
 * Java Calculator Application
 * A simple console-based calculator that performs basic arithmetic operations
 * 
 * Features:
 * - Addition, Subtraction, Multiplication, Division
 * - Error handling for invalid inputs and division by zero
 * - Continuous operation until user chooses to exit
 * - Clean and user-friendly interface
 */

import java.util.Scanner;

public class Calculator {
    
    /**
     * Main method - entry point of the application
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        displayWelcomeMessage();
        
        while (running) {
            try {
                // Get first number
                System.out.print("\nEnter first number (or 'exit' to quit): ");
                String input1 = scanner.nextLine();
                
                if (shouldExit(input1)) {
                    running = false;
                    continue;
                }
                
                // Get operator
                System.out.print("Enter operator (+, -, *, /): ");
                String operator = scanner.nextLine();
                
                if (shouldExit(operator)) {
                    running = false;
                    continue;
                }
                
                // Get second number
                System.out.print("Enter second number: ");
                String input2 = scanner.nextLine();
                
                if (shouldExit(input2)) {
                    running = false;
                    continue;
                }
                
                // Parse numbers
                double num1 = Double.parseDouble(input1);
                double num2 = Double.parseDouble(input2);
                
                // Perform calculation
                double result = calculate(num1, num2, operator);
                
                // Display result
                displayResult(num1, num2, operator, result);
                
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Please enter valid numbers!");
            } catch (ArithmeticException e) {
                System.out.println("❌ Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("❌ An unexpected error occurred: " + e.getMessage());
            }
        }
        
        displayGoodbyeMessage();
        scanner.close();
    }
    
    /**
     * Displays the welcome message
     */
    private static void displayWelcomeMessage() {
        System.out.println("🎯 JAVA CALCULATOR APPLICATION");
        System.out.println("================================");
        System.out.println("Available operations: +, -, *, /");
        System.out.println("Type 'exit' at any time to quit");
        System.out.println("================================");
    }
    
    /**
     * Checks if the user wants to exit
     */
    private static boolean shouldExit(String input) {
        return input.equalsIgnoreCase("exit");
    }
    
    /**
     * Performs the calculation based on the operator
     */
    private static double calculate(double num1, double num2, String operator) {
        switch (operator) {
            case "+":
                return num1 + num2;
            case "-":
                return num1 - num2;
            case "*":
                return num1 * num2;
            case "/":
                if (num2 == 0) {
                    throw new ArithmeticException("Division by zero is not allowed!");
                }
                return num1 / num2;
            default:
                throw new IllegalArgumentException("Invalid operator! Please use +, -, *, or /");
        }
    }
    
    /**
     * Displays the calculation result
     */
    private static void displayResult(double num1, double num2, String operator, double result) {
        System.out.println("✅ Result: " + num1 + " " + operator + " " + num2 + " = " + result);
    }
    
    /**
     * Displays the goodbye message
     */
    private static void displayGoodbyeMessage() {
        System.out.println("\n👋 Thank you for using the Java Calculator!");
        System.out.println("🌟 Have a great day!");
    }
}
