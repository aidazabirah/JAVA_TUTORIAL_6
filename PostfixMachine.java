import java.util.ArrayDeque;
import java.util.Scanner;

public class PostfixMachine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();

        if (!line.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            sc.close();
            return;
        }
        
        String expr = line.substring(0, line.length() - 1).trim();
        String[] tokens = expr.split("\\s+");
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                switch (token) {
                    case "+":
                        stack.push(operand1 + operand2);
                        break;
                    case "-":
                        stack.push(operand1 - operand2);
                        break;
                    case "*":
                        stack.push(operand1 * operand2);
                        break;
                    case "/":
                        stack.push(operand1 / operand2);
                        break;
                }
            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        System.out.println(stack.pop());
        sc.close();
    }
}
