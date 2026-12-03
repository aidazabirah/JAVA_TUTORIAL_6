import java.util.*;
import java.util.ArrayDeque;
import java.util.Scanner;

public class InfixPostfixConverter
{
	private static int precedence(String operator) 
	{
        switch (operator) 
        {
            case "+":
            case "-":
                return 1;
            case "*":
            case "/":
                return 2;
            default:
                return 0;
        }
	}

	private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    public static String toPostfix(String infix) {
        if (infix == null || infix.trim().isEmpty()) {
            return "";
        }

        List<String> output = new ArrayList<>();
        Deque<String> stack = new ArrayDeque<>();
        
        StringTokenizer tokenizer = new StringTokenizer(infix, "+-*/() ", true);

        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken().trim();
            if (token.isEmpty()) {
                continue;
            }

            if (token.equals("(")) {
                stack.push(token);
            } else if (token.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    output.add(stack.pop());
                }
                if (!stack.isEmpty() && stack.peek().equals("(")) {
                    stack.pop(); // Discard '('
                }
            } else if (isOperator(token)) {
                while (!stack.isEmpty()
                        && !stack.peek().equals("(")
                        && precedence(stack.peek()) >= precedence(token)) {
                    output.add(stack.pop());
                }
                stack.push(token);
            } else {
                output.add(token);
            }
        }

        while (!stack.isEmpty()) {
            String top = stack.pop();
            if (!top.equals("(")) {
                output.add(top);
            }
        }

        return String.join(" ", output);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            System.out.println(toPostfix(line));
        }
        scanner.close();
    }
}
