public class nestedLoop {
    public static void main(String[] args) throws Exception {
        // nested loop = a loop inside of another loop

        // Example of an Matrix
        int rows = 3;
        int columns = 3;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print("(" + i + ", " + j + ") ");
            }
            System.out.println();
        }
    }
}
