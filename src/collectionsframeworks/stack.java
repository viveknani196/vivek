package collectionsframeworks;

import java.util.Stack;

public class stack {
public static void main(String[] args) {
	
       Stack<String> stack = new Stack<>();

stack.push("A");
stack.push("B");
stack.push("C");

System.out.println(stack.pop()); // C
System.out.println(stack.peek()); // B
}
}

