
// JOptionPane class is used to create a dialog box to take input from the user
import javax.swing.JOptionPane;

public class interactBox {
    public static void main(String[] args) throws Exception {
        // Create a dialog box to take input from the user
        String name = JOptionPane.showInputDialog("Enter your name: ");
        // Display a message dialog box to greet the user
        JOptionPane.showMessageDialog(null, "Hello " + name + "!");

        // Create a dialog box to take input from the user and convert it to an integer
        int age = Integer.parseInt(JOptionPane.showInputDialog("Enter your age: "));
        JOptionPane.showMessageDialog(null, "You are " + age + " years old.");

        // Create a dialog box to take input from the user and convert it to a double
        double height = Double.parseDouble(JOptionPane.showInputDialog("Enter your height in meters: "));
        JOptionPane.showMessageDialog(null, "You are " + height + " meters tall.");
    }
}
