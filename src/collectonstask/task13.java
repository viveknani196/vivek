package collectonstask;
import java.util.Stack;
public class task13 {
	public static void main(String[] args) {     
		String input = "(())(" ;           
        Stack<Character> stack = new Stack<>();
 
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
 
            if (ch == '(') {
                stack.push(ch);   //
            }
            else if (ch == ')') {
                if (stack.isEmpty()) {
                    System.out.println("not Balanced");
                    return;
                }
                stack.pop();
            }
        }
        if (stack.isEmpty()) {
            System.out.println("True");
        }
        else {
            System.out.println("False");
        }
	}
 
	}

