import javax.swing.*;

public class CalculatorJOptionPane {
    public static void main(String[] args) {
        while (true) {
            // Taking first number
            String num1Str = JOptionPane.showInputDialog("Enter first number:");
            if (num1Str == null) break; // If user cancels

            // Taking second number
            String num2Str = JOptionPane.showInputDialog("Enter second number:");
            if (num2Str == null) break; 

            double num1, num2;
            try {
                num1 = Double.parseDouble(num1Str);
                num2 = Double.parseDouble(num2Str);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid number! Try again.");
                continue;
            }

            // Choosing operation
            String[] options = { "Add (+)", "Subtract (-)", "Multiply (*)", "Divide (/)", "Exit" };
            int choice = JOptionPane.showOptionDialog(
                    null,
                    "Choose an operation:",
                    "Calculator",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == 4 || choice == JOptionPane.CLOSED_OPTION) break; // Exit

            double result = 0;
            switch (choice) {
                case 0: result = num1 + num2; break; // Add
                case 1: result = num1 - num2; break; // Subtract
                case 2: result = num1 * num2; break; // Multiply
                case 3:
                    if (num2 != 0) result = num1 / num2;
                    else {
                        JOptionPane.showMessageDialog(null, "Error: Division by zero!");
                        continue;
                    }
                    break;
            }

            // Show result
            JOptionPane.showMessageDialog(null, "Result: " + result);
        }
    }
}
