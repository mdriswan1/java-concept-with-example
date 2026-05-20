package list;

import java.util.Stack;

public class WorkingWithStack {
	public static void main(String[] args) {
		Stack<String> stack=new Stack<String>();
		stack.push("Arun");
		stack.push("mohan");
		stack.push("vasu");
		stack.push("deepa");
		System.out.println("stack after pushes "+stack);
		System.out.println("top element (peek) :"+stack.peek());
		System.out.println("popped : "+stack.pop());
		System.out.println("stack after pop "+stack );
		System.out.println("is stack is empty "+stack.isEmpty());
	}
}
