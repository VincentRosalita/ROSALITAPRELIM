
package rosalitaprelim;

import java.util.Scanner;

public class ROSALITAPRELIM {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        float amount, tot;
        int interest;
        
        
        System.out.print("Enter pricipal amount: ");
        amount = sc.nextFloat();
        
        System.out.print("Enter annual interest rate (%): ");
        interest = sc.nextInt();
        
        tot = amount * interest; 
        
        System.out.println("Interest for one year: "+tot);
        
        
    }
    
}
