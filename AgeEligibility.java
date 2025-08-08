import java.util.*;
class AgeEligibility{
    public static void main(String[] args) {
        int age;
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter your age: ");
        age = scan.nextInt();
        if(age >=18){
            System.out.print("You are an Adult");
        }
        else{
            System.out.print("You are not an Adult");
        }
    }
}