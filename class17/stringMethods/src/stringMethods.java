public class stringMethods {
    public static void main(String[] args) throws Exception {
        String name = "Henry";

        // name.equals(args) = compares the content of the string
        boolean result = name.equals("Henry");
        System.out.println(result);

        // name.equalsIgnoreCase(args) = compares the content of the string, ignoring
        // case
        boolean result2 = name.equalsIgnoreCase("henry");
        System.out.println(result2);

        // name.length() = returns the length of the string
        int result3 = name.length();
        System.out.println(result3);

        // name.charAt(index) = returns the character at the specified index
        char result4 = name.charAt(0);
        System.out.println(result4);

        // name.indexOf(args) = returns the index of the first occurrence of the
        // specified character(s) in the string
        int result5 = name.indexOf("e");
        System.out.println(result5);

        // name.isEmpty() = checks if the string is empty
        boolean result6 = name.isEmpty();
        System.out.println(result6);

        // name.toUpperCase() = converts the string to uppercase
        String result7 = name.toUpperCase();
        System.out.println(result7);

        // name.toLowerCase() = converts the string to lowercase
        String result8 = name.toLowerCase();
        System.out.println(result8);

        // name.trim() = removes whitespace from both ends of the string
        String name2 = "     Henry     ";
        String result9 = name2.trim();
        System.out.println(result9);

        // name.replace(oldChar, newChar) = replaces all occurrences of oldChar with
        // newChar in the string
        String result10 = name.replace("H", "J");
        System.out.println(result10);
    }
}
