public class twoDArray {
    public static void main(String[] args) throws Exception {
        // 2D array = an array of arrays

        // int 2D array
        int[][] numbers = new int[3][3];

        int n = 0;

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                numbers[i][j] = n;
                n++;
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }

        // String 2D array
        String[][] names = {
                { "Bob", "John", "Steve" },
                { "Mary", "Sally", "Sue" },
                { "Tom", "Jerry", "Spike" }
        };

        for (int i = 0; i < names.length; i++) {
            for (int j = 0; j < names[i].length; j++) {
                System.out.print(names[i][j] + " ");
            }
            System.out.println();
        }
    }
}
