import java.util.ArrayDeque;
import java .util.Scanner;

public class SymbolChecker 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();

        if (!line.endsWith(";")) 
        {
            System.out.println("ERROR: no END OF STRING in the expression");
            sc.close();
            return;
        }
        
        ArrayDeque<Character> stack =  new ArrayDeque<>();
        boolean balanced = true;
        
        for (int i = 0; i < line.length() - 1; i++) {
            char ch = line.charAt(i);

            if (ch == '(' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']') {
                if (stack.isEmpty()) {
                    balanced = false;
                    break;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') || (ch == ']' && top != '[')) {
                    balanced = false;
                    break;
                }
            }
        }

        if (balanced && stack.isEmpty()) {
            System.out.println("Balance");
        } else {
            System.out.println("Unbalance");
        }
        sc.close();
	}

}
