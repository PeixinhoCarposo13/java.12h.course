public class arraysJava {
    public static void main(String[] args) throws Exception {
        // arrays = used to store multiple values in a single variable.

        // int array
        int[] numbers = new int[5];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i;
        }
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        // String array
        String[] names = { "Bob", "John", "Steve", "Mary" };
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i]);
        }
    }
}
