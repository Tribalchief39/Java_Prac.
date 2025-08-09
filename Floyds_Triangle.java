
import java.util.*;
class Floyds_Triangle{
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = scan.nextInt();
        int num = 1; // Starting number for Floyd's Triangle
        
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++; // Increment the number for the next position
            }
            System.out.println(); // Move to the next line after each row
        }
    
    }
    
}