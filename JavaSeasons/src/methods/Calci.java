package methods;

import java.util.Scanner;

public class Calci {
	
	public void natSum() {
		
		Scanner n = new Scanner(System.in);// 
		int num = n.nextInt();
		System.out.println(" Enter the value of num");
		System.out.println("sum of n natural numbers is " +(num*(num+1)/2));
		
	}
	
	public void natSum1(int num) {
		
		System.out.println("sum of n natural numbers is " +(num*(num+1)/2));
		
	}
	
	public int natSum2(int num) {
		
        return (num*(num+1)/2);
		
	}
	
	public int natSum3() {
		Scanner n = new Scanner(System.in);
		int num = n.nextInt();
		System.out.println(" Enter the value of num");
		int sum=  (num*(num+1)/2);
		return sum;
		
		
		
	}

}
