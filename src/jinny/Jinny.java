
package jinny;

import java.util.Scanner;

public class Jinny {


    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      
        System.out.println("Enter price of item: ");
        double price = scanner.nextDouble();
        
        System.out.println("Enter Quantity: ");
        double quantity = scanner.nextDouble();
        
        double tAmt = price*quantity;
        
        System.out.println("Total Amount: " + tAmt);
        
        
        
    }
    
}
