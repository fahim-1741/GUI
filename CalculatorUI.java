import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CalculatorUI extends JFrame implements ActionListener {

    private JTextField display;

    private double firstNumber = 0;
    private String operator = "";

    
    private String[] buttons = {
            "7", "8", "9", "*",
            "4", "5", "6", "/",
            "2", "3", "1", "-",
            "c", "0", "=", "+"
    };

    public CalculatorUI() {

        setTitle("Calculator");
        setSize(350, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

       
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

      
        JPanel panel = new JPanel(new GridLayout(4, 4, 5, 5));

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String input = e.getActionCommand();

     
        if (input.equals("C")) {
            display.setText("");
            firstNumber = 0;
            operator = "";
            return;
        }

      
        if (input.equals("+") || input.equals("-") ||
            input.equals("*") || input.equals("/")) {

            firstNumber = Double.parseDouble(display.getText());
            operator = input;
            display.setText("");
            return;
        }

       
        if (input.equals("=")) {

            double secondNumber = Double.parseDouble(display.getText());
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "*":
                    result = firstNumber * secondNumber;
                    break;
                case "/":
                    if (secondNumber != 0)
                        result = firstNumber / secondNumber;
                    else {
                        display.setText("Error");
                        return;
                    }
                    break;
            }

            display.setText(String.valueOf(result));
            operator = "";
            return;
        }
        display.setText(display.getText() + input);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorUI());
    }
}
