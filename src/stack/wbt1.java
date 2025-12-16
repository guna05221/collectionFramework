package stack;

public class wbt1 {
	public static void main(String[] args) {
		
		MyStack bag = new MyStack();
		
		bag.push(2);
		bag.push(9.65);
		bag.push("hello world");
		
		bag.isEmpty();
		
		System.out.println(bag);
		
		bag.peek();
		
		bag.pop();
		bag.pop();
		
		bag.peek();
		
		
	}
}

//(2) push into the stack
//(9.65) push into the stack
//(hello world) push into the stack
//(true) push into the stack
//[2, 9.65, hello world, true]
//Top element : (true)
//(true) is remooved from stack
//(hello world) is remooved from stack
//Top element : (9.65)
//[2, 9.65]

