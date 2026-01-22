
import java.util.*;

public class condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Prompt user for age input
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // Check if age is 18 or older
        if (age >= 18) {
            System.out.println("You are an adult.");
        } else {
            System.out.println("You are not an adult.");
        }

        sc.close();
    }
}



