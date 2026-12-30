public class switchVariables {
    public static void main(String[] args) throws Exception {

        String a = "water";
        String b = "fire";
        String temp = null;

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        temp = a;
        a = b;
        b = temp;
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("temp = " + temp);
    }
}
