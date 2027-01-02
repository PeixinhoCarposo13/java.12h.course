public class logicalOperators {
    public static void main(String[] args) throws Exception {
        // Logical operators = used to connect two or more expressions
        // && = (AND) both conditions must be true
        // || = (OR) either condition must be true
        // ! = (NOT) reverses the result, returns false if the result is true

        int temperature = 22;
        int humidity = 80;

        // Here it is possible to use AND, OR and NOT logical operators to check the
        // conditions of temperature and humidity.
        if (temperature > 20 && humidity > 70) {
            System.out.println("It's hot and humid.");
        }
        if (temperature > 20 || humidity > 70) {
            System.out.println("It's either hot or humid.");
        }
        if (!(temperature < 20)) {
            System.out.println("It's not cold.");
        }
    }
}
