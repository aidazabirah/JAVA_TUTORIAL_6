import java.util.*;

public class BalanceHtmlTags 
{
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String html = sc.nextLine();

        ArrayDeque<String> stack = new ArrayDeque<>();
        boolean balanced = true;

        for (int i = 0; i < html.length(); i++) 
        {
            if (html.charAt(i) == '<') 
            {
                int closeBracket = html.indexOf('>', i + 1);
                if (closeBracket == -1) 
                {
                    balanced = false;
                    break;
                }
                
                String tag = html.substring(i + 1, closeBracket).trim();

                if (tag.startsWith("/")) 
                {
                    String tagName = tag.substring(1);
                    if (stack.isEmpty() || !stack.pop().equals(tagName)) 
                    {
                        balanced = false;
                        break;
                    }
                } else {
                    stack.push(tag);
                }
                i = closeBracket;
            }
        }

        if (balanced && stack.isEmpty()) {
            System.out.println("Balance");
        } else {
            System.out.println("Not balance");
        }
    }
}
