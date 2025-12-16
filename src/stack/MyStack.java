package stack;

import java.util.Arrays;
import java.util.Objects;

public class MyStack {
	
	// 'top' stores the index of the last inserted element
    // If top = -1 → stack is empty
	private int top;
	
	// Array to store stack elements
    // Object type allows storing any data type
	private Object[] stack;
	
	// 'size' defines the maximum capacity of the stack
	private int size;
	
	MyStack(){
		stack=new Object[10];			// Create stack array
		top = -1;
	}
	
	// Constructor: initializes stack size and variables
	public MyStack (int size) {
		this.size=size;
		stack = new Object[size];		// Create stack array
		top = -1;						// Initialize stack as empty
	}
	
	// ================= PUSH OPERATION =================
    // Adds an element to the top of the stack
	public void push(Object ele) {
		
		// Check if stack is full
		// If true print Stack Overflow
		// Else add the element to the stack in top index
		if(top == stack.length-1) {
			System.out.println("Stack Overflow!");
			return; // Stop execution if stack is full
		}
		
		// Increment top and insert element
		stack[++top]=ele;
		
		// Display confirmation message
		System.out.println("("+ele+")"+ " push into the stack");
	}

	// ================= POP OPERATION =================
    // Removes the top element from the stack
	public void pop() {
		
		// Check if stack is empty
		// If true print Stack already empty
		// Else remove the top element from the stack
		if(top == -1) {
			System.out.println("Stack already empty...");
			return; // Stop execution if no elements exist
		}
		
		// Display the removed element
		System.out.println("("+stack[top]+")"+" is remooved from stack");
		
		// Remove element and decrement top
        stack[top--] = null; // null avoids memory leak
	}

	// ================= PEEK OPERATION =================
    // Displays the top element without removing it
	public void peek() {
		
		// Check if stack is empty
		// If true print stack is empty
		// Else display the top element
		if (top == -1) {
			System.out.println("Stack is empty");
		    return;
		}
		
		// Display top element
		System.out.println("Top element : "+"("+stack[top]+")");
	}
	
	public void isEmpty() {
		System.out.println("Is it empty : "+ (top==-1)); 
	}

	// ================= toString METHOD =================
    // Converts stack elements into a string format
	@Override
	public String toString() {
		
		// If stack is empty, return empty brackets
        if (top == -1) {
            return "[]";
        }
        
        // StringBuffer is used to build string efficiently
        StringBuffer value = new StringBuffer("[");

        // Loop through stack elements from bottom to top
        for (int i = 0; i <= top; i++) {
            value.append(stack[i]); // Add element to string

            // Add comma except after last element
            if (i < top) {
                value.append(", ");
            }
        }

        // Close the bracket
        value.append("]");

        // Return final string
        return value.toString();
	}
}
