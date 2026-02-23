package methods;

import java.util.Scanner;

public class MethodsDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MethodsDemo2 a1= new MethodsDemo2();
		a1.greet();
		a1.greet();
		a1.greet();
		}

	public void greet() {

		Scanner input= new Scanner(System.in );
	String name=	input.next();
	System.out.println("hi " + name);
	
		String name1 ="How are you";;
		System.out.println("hi " + name1);
	}
}
