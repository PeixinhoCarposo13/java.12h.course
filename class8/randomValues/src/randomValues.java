
// Random class is used to generate random numbers
import java.util.Random;

public class randomValues {
    public static void main(String[] args) throws Exception {
        // Create an instance of the Random class
        Random rand = new Random();

        int x = rand.nextInt(10); // Generate a random integer between 0 and 9
        System.out.println("Random integer between 0 and 9: " + x);

        int y = rand.nextInt(10) + 1; // Generate a random integer between 1 and 10
        System.out.println("Random integer between 1 and 10: " + y);

        double z = rand.nextDouble(); // Generate a random double between 0.0 and 1.0
        System.out.println("Random double between 0.0 and 1.0: " + z);

        Boolean b = rand.nextBoolean(); // Generate a random boolean value
        System.out.println("Random boolean value: " + b);

    }
}
