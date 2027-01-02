import java.util.Scanner;

public class whileLoop {
    public static void main(String[] args) throws Exception {
        // While loop = executes a block of code as long as the condition is true
        Scanner sc = new Scanner(System.in);

        int i = 1;
        String name;

        while (i <= 10) {
            System.out.println(i);
            i++;
        }
        do {
            System.out.println("What is your name?");
            name = sc.nextLine();
        } while (name.isEmpty());
        System.out.println("Hello " + name);

        sc.close();
    }

}
