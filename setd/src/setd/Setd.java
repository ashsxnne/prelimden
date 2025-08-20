package setd;

import java.util.Scanner;


public class Setd {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter price per kilogram of rice: ");
        double pricePerKg = scanner.nextDouble();
        
        System.out.print("Enter weight purchased (kg): ");
        double weightPurchased = scanner.nextDouble();
        
        double totalCost = pricePerKg * weightPurchased;
        
        System.out.println("Total cost: " + totalCost);
               
        scanner.close();
    }
    
}
