public class ifElse {
    public static void main(String[] args) throws Exception {
        // if statement is used to check a condition and execute a block of code if the
        // condition is true
        int age = 12;
        if (age >= 60) {
            System.out.println("You are a senior citizen.");
        } else if (age >= 18) {
            System.out.println("You are an adult.");
        } else {
            System.out.println("You are not an adult.");
        }
    }
}
