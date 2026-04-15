import java.awt.*;
import java.util.Set;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {
    private final int calcWidth = 360;
    private final int calcHeight = 540;
    private boolean isResult = false;

    private final Color lightGray = new Color(95, 99, 104);
    private final Color coldGray = new Color(128, 134, 139);
    private final Color darkGray = new Color(60, 64, 67);
    private final Color lightGreen = new Color(19, 101, 53);

    private final String[] buttonValues = {
            "AC", "+/-", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "√", "="
    };

    private final Set<String> rightSymbols = Set.of("÷", "×", "-", "+", "=");
    private final Set<String> topSymbols = Set.of("AC", "+/-", "%");

    private final JFrame frame = new JFrame("Calculator");
    private final JLabel displayLabel = new JLabel();
    private final JPanel displayPanel = new JPanel();
    private final JPanel buttonsPanel = new JPanel();

    private String A = "0";
    private String operator = null;
    private String B = null;

    Calculator() {
        frame.setSize(calcWidth, calcHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(lightGray);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5, 4));
        buttonsPanel.setBackground(lightGray);
        frame.add(buttonsPanel);

        Font buttonFont = new Font("Arial", Font.PLAIN, 30);

        for (int i = 0; i < buttonValues.length; i++) {
            JButton button = new JButton();
            String buttonValue = buttonValues[i];
            button.setFont(buttonFont);
            button.setText(buttonValue);
            button.setFocusable(false);
            button.setBorder(new LineBorder(lightGray));
            if (topSymbols.contains(buttonValue)) {
                button.setBackground(coldGray);
                button.setForeground(Color.white);
            } else if (rightSymbols.contains(buttonValue)) {
                button.setBackground(lightGreen);
                button.setForeground(Color.white);
            } else {
                button.setBackground(darkGray);
                button.setForeground(Color.white);
            }
            buttonsPanel.add(button);

            button.addActionListener(e -> handleButtonClick(((JButton) e.getSource()).getText()));
        }

        frame.setVisible(true);
    }

    private void handleButtonClick(String value) {
        if (rightSymbols.contains(value)) {
            handleOperator(value);
        } else if (topSymbols.contains(value)) {
            handleTopSymbol(value);
        } else {
            handleInput(value);
        }
    }

    private void handleOperator(String value) {
        if (value.equals("=")) {
            if (operator == null)
                return;

            B = displayLabel.getText();
            double numA = Double.parseDouble(A);
            double numB = Double.parseDouble(B);
            double result;

            switch (operator) {
                case "+" -> result = numA + numB;
                case "-" -> result = numA - numB;
                case "×" -> result = numA * numB;
                case "÷" -> {
                    if (numB == 0) {
                        displayLabel.setText("Error");
                        clearAll();
                        return;
                    }
                    result = numA / numB;
                }
                default -> {
                    return;
                }
            }

            displayLabel.setText(removeZeroDecimal(result));
            isResult = true;
            clearAll();
        } else {
            if (operator == null) {
                A = displayLabel.getText();
                displayLabel.setText("0");
                B = "0";
            }
            operator = value;
            isResult = false;
        }
    }

    private void handleTopSymbol(String value) {
        switch (value) {
            case "AC" -> {
                clearAll();
                displayLabel.setText("0");
            }
            case "+/-" -> {
                double num = Double.parseDouble(displayLabel.getText());
                displayLabel.setText(removeZeroDecimal(num * -1));
                isResult = true;
            }
            case "%" -> {
                double num = Double.parseDouble(displayLabel.getText());
                displayLabel.setText(removeZeroDecimal(num / 100));
                isResult = true;
            }
        }
    }

    private void handleInput(String value) {
        switch (value) {
            case "." -> {
                if (isResult) {
                    displayLabel.setText("");
                    isResult = false;
                } else if (!displayLabel.getText().contains(".")) {
                    displayLabel.setText(displayLabel.getText() + value);
                }
            }
            case "√" -> {
                double num = Double.parseDouble(displayLabel.getText());
                if (num >= 0) {
                    displayLabel.setText(removeZeroDecimal(Math.sqrt(num)));
                    isResult = true;
                }
            }
            default -> {
                if ("0123456789".contains(value)) {
                    if (isResult) {
                        displayLabel.setText(value);
                        isResult = false;
                    } else if (displayLabel.getText().equals("0")) {
                        displayLabel.setText(value);
                    } else {
                        displayLabel.setText(displayLabel.getText() + value);
                    }
                }
            }
        }
    }

    private void clearAll() {
        A = "0";
        operator = null;
        B = null;
    }

    private String removeZeroDecimal(double numDisplay) {
        if (numDisplay % 1 == 0) {
            return Integer.toString((int) numDisplay);
        }
        return Double.toString(numDisplay);
    }
}
