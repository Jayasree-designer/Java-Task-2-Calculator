import java.util.Scanner;   // Scanner is used to take input from keyboard

public class Calculator {

    // Instance variable (belongs to object)
    int instanceVar = 10;

    // Static variable (belongs to class)
    static int staticVar = 20;

    public static void main(String[] args) {

        // ===== 1. Primitive Data Types =====
        byte b = 10;        // 1 byte memory
        short s = 100;      // 2 bytes memory
        int i = 1000;       // 4 bytes memory
        long l = 10000L;    // 8 bytes memory
        float f = 10.5f;    // 4 bytes memory
        double d = 99.99;   // 8 bytes memory
        char c = 'A';       // 2 bytes (Unicode)
        boolean flag = true; // true or false

        // ===== 2. Taking input from user =====
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();   // double allows decimal values

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0); // char for single character

        double result = 0.0; // stores calculation result

        // ===== 3. Calculator logic =====
        if (operator == '+') {
            result = num1 + num2;
        } 
        else if (operator == '-') {
            result = num1 - num2;
        } 
        else if (operator == '*') {
            result = num1 * num2;
        } 
        else if (operator == '/') {

            // Handling division by zero
            if (num2 != 0) {
                result = num1 / num2;
            } else {
                System.out.println("Error: Cannot divide by zero");
                return;
            }

        } 
        else {
            System.out.println("Invalid operator entered");
            return;
        }

        // ===== 4. Formatted output =====
        System.out.printf("Result: %.2f\n", result);

        // ===== 5. Type Casting =====
        int castedInt = (int) result;  // double to int (narrowing)
        double castedDouble = castedInt; // int to double (widening)

        System.out.println("After double to int casting: " + castedInt);
        System.out.println("After int to double casting: " + castedDouble);

        // ===== 6. Local variable =====
        int localVar = 5; // exists only inside main method
        System.out.println("Local Variable value: " + localVar);

        sc.close(); // close scanner
    }
}