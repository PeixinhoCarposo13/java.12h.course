import java.util.Scanner;

public class hypotenuse {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        double a, b, c;

        System.out.print("Enter the length of side a: ");
        a = sc.nextDouble();

        System.out.print("Enter the length of side b: ");
        b = sc.nextDouble();

        c = Math.sqrt(a * a + b * b);

        System.out.println("The length of the hypotenuse is: " + c);

        sc.close();
    }
}
