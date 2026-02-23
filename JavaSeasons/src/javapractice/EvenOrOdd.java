package javapractice;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {

        Scanner input= new Scanner(System.in);
        int digit= input.nextInt();
        if(digit%2==0) {
        	System.out.println("Even Number");
        }
        else {
        	System.out.println("Odd Number");
     
        }
        input.close();
	}

}
