
//Scanner class is used to take input from the user
import java.util.Scanner;

public class userInput {
    public static void main(String[] args) throws Exception {

        // This method is used to take input from the user.
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        // .nextLine is used to read a line of text from the user.
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        // .nextInt is used to read an integer from the user.
        int age = sc.nextInt();

        // after using .nextInt(), we need to consume the newline character left in the
        // input buffer.
        sc.nextLine(); // Consume the newline character

        System.out.println("Hello, " + name + "!");
        System.out.println("You are " + age + " years old.");

        // Close the scanner to prevent resource leaks
        sc.close();
    }
}
