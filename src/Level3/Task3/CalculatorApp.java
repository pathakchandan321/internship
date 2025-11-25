package Level3.Task3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorApp extends JFrame implements ActionListener {

    private JTextField display;
    private String operator = "";
    private double firstNumber = 0;

    public CalculatorApp() {

        setTitle("Java Calculator");
        setSize(300, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 5, 5));

        String[] buttons = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0",".","=","+",
                "C"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.addActionListener(this);
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();

        if (command.matches("[0-9.]")) {
            display.setText(display.getText() + command);
        }
        else if (command.matches("[+\\-*/]")) {
            operator = command;
            firstNumber = Double.parseDouble(display.getText());
            display.setText("");
        }
        else if (command.equals("=")) {
            double secondNumber = Double.parseDouble(display.getText());
            double result = performOperation(firstNumber, secondNumber, operator);
            display.setText(String.valueOf(result));
        }
        else if (command.equals("C")) {
            display.setText("");
            operator = "";
            firstNumber = 0;
        }
    }

    private double performOperation(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/":
                if (b == 0) return 0;
                return a / b;
            default: return 0;
        }
    }

    public static void main(String[] args) {
        new CalculatorApp();
    }
}

