import java.util.*;
class Switch{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter your choice: ");
        int choice = scan.nextInt();

        switch (choice) {
            case 1 : System.out.println("Hello"); 
            break;

            case 2 : System.out.println("Namaste");
            break;

            case 3 : System.out.println("Bonjour");
            break;

            default: System.out.println("Invalid Choice"); 
        } 
    }
}