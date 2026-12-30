public class expression {
    public static void main(String[] args) throws Exception {

        int friend = 10;

        // this is an expression that adds an value.
        friend = friend + 1;
        System.out.println(friend);

        // this is an expression that subtracts an value.
        friend = friend - 1;
        System.out.println(friend);

        // this is an expression that multiplies an value.
        friend = friend * 2;
        System.out.println(friend);

        // this is an expression that divides an value.
        friend = friend / 2;
        System.out.println(friend);

        // this is an expression that gets the remainder of an value.
        friend = friend % 2;
        System.out.println(friend);

        // this is an shortcut to add 1.
        friend++;
        System.out.println(friend);

        // this is an shortcut to subtract 1.
        friend--;
        System.out.println(friend);

        // If you divide an integer by another integer, the result will be an integer.
        // The decimal part will be truncated.
        // For example, 5 / 2 will result in 2, not 2.5.
        // To get a decimal result, you can cast one of the integers to a double
        // before performing the division.
        double result = (double) 5 / 2;
        System.out.println(result);
    }
}
