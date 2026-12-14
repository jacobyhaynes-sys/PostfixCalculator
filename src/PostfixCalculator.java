
import java.util.Stack;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class PostfixCalculator {

    public static int evaluatePostfix(String postfixExpression) {

        Stack<Integer> stack = new Stack<>();

        postfixExpression = postfixExpression.trim();

        if (postfixExpression.isEmpty()) {
            throw new IllegalArgumentException("Empty expression");
        }

        String[] tokens;

        // Separate single-digit or multi-digit operands
        if (postfixExpression.matches(".*\\s.*")) {
            tokens = postfixExpression.split("\\s+");
        } else {
            tokens = postfixExpression.split("");
        }

        for (String token : tokens) {

            if (token.matches("[0-9]+")) {
                stack.push(Integer.parseInt(token));

            } else if (isOperator(token)) {

                if (stack.size() < 2) {
                    throw new IllegalArgumentException(
                            "Not enough operands");
                }

                int right = stack.pop();
                int left = stack.pop();
                int result;

                switch (token) {
                    case "+":
                        result = left + right;
                        break;

                    case "-":
                        result = left - right;
                        break;

                    case "*":
                        result = left * right;
                        break;

                    case "/":
                        if (right == 0) {
                            throw new IllegalArgumentException(
                                    "Cannot divide by zero");
                        }
                        result = left / right;
                        break;

                    case "%":
                        if (right == 0) {
                            throw new IllegalArgumentException(
                                    "Cannot use modulo by zero");
                        }
                        result = left % right;
                        break;

                    default:
                        throw new IllegalArgumentException(
                                "Invalid operator");
                }

                stack.push(result);

            } else {
                throw new IllegalArgumentException("Invalid input");
            }
        }

        // Only one result should remain
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Too many operands");
        }

        return stack.pop();
    }

    public static boolean isOperator(String token) {
        return token.equals("+") ||
               token.equals("-") ||
               token.equals("*") ||
               token.equals("/") ||
               token.equals("%");
    }

    public static void evaluateFile(String fileName) {

        try (Scanner fileReader = new Scanner(new File(fileName))) {

            while (fileReader.hasNextLine()) {

                String expression = fileReader.nextLine();

                try {
                    int result = evaluatePostfix(expression);

                    System.out.println(expression + " = " + result);

                } catch (IllegalArgumentException e) {
                    System.out.println(expression + " = Error: "
                            + e.getMessage());
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("File could not be found.");
        }
    }

    public static void main(String[] args) {

        System.out.println("Postfix Calculator");
        System.out.println("------------------");

        evaluateFile("expressions.txt");
    }
}

