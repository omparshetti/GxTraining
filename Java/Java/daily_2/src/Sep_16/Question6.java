
// 6.	Implement a Stack of integers. Push 5 elements into the stack, pop the top element, and display the current state of the stack

package Sep_16;

import java.util.Stack;

public class Question6 {

	public static void main(String[] args) {
		
		Stack<Integer> stack = new Stack<>();
		
		// pushing elements into the stack
		stack.push(5);
		stack.push(2);
		stack.push(9);
		stack.push(26);
		stack.push(11);
		
		// popping the top element 
		stack.pop(); // 11 would be popped
		
		System.out.println("Current Status of the Stack after popping the element : " + stack);
		
	}
}
