//Simulate a simple Undo feature using Stack<String>.
//•	Push three actions: "Open File", "Edit File", "Save File".
//•	Pop the last action (undo).
//•	Peek at the current top action.
//•	Print the stack after each operation.
package collectonstask;

import java.util.Stack;

public class task4 {
public static void main(String[] args) {
	Stack<String> action=new Stack<>();
	action.push("open file");
	action.push("edit file");
	action.push("Save file");
	System.out.println(action);
    System.out.println(action.pop());
    System.out.println(action.peek());
    System.out.println(action);
    }
}
