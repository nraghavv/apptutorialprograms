// PROGRAM 1 - TUTORIAL 3
import java.util.Scanner;

public class SupermarketBill {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        // Step 1: Create an array to store prices of 5 products
        double[] prices = new double[5];
        
        // Step 2: Read prices using a for loop
        System.out.println("Enter prices of 5 products:");
        for (int i = 0; i < 5; i++) {
            prices[i] = sc.nextDouble();
        }
        
        // Step 3: Calculate total bill using a for loop
        double total = 0;
        for (int i = 0; i < 5; i++) {
            total = total + prices[i];
        }
        
        // Step 4: Display the total bill
        System.out.println("Total Bill : " + total);
        
        // Step 5: Check discount condition using if statement
        if (total > 5000) {
            System.out.println("Discount Applicable");
        } else {
            System.out.println("No Discount");
        }
        
        sc.close();
    }
}
