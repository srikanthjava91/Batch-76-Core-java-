package com.collectionsframework;

import java.util.Stack;

//Stack is Working Based on LIFO : Last In First out --> 
public class TestStackDemo1 {

	public static void main(String[] args) {

		Stack<String> books = new Stack<>();

		books.push("J2SE");
		books.push("J2EE");
		books.push("SPRING");
		books.push("SPRING BOOT");
		books.push("REACT");
		books.push("MYSQL");
		books.push("system design");

//		Removes the object at the top of this stack and 
//		returns that object as the value of this function.
		books.pop();

//		Looks at the object at the top of this stack without removing it from the stack.
		books.peek();

		if (books.empty()) {
			books.push("Microservices ");
		} else {
			books.push("Microservices + AI + FDE");
		}

		System.out.println(books.search("Java"));//
		System.out.println(books);

	}

}
