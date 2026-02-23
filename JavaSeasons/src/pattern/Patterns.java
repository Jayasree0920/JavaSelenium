package pattern;

import java.util.Iterator;

public class Patterns {

	public static void main(String[] args) {
		
 
	//	Patterns.pattern1(5);
		
		//Patterns.patterns2(5);
		
		//Patterns.patterns3(5);
		
		//Patterns.patterns4a(5);
		Patterns.patterns4b(5);
		
		
	}
	
	

	private static void patterns4b(int n) {

      for (int i = 1; i <=n; i++) {
    	  for (int j = 1; j <=i; j++) {
    		  
    		  System.out.print (j);
			
		}
    	  System.out.println();
		
	}
		
	}



	private static void patterns4a(int n) {

      for (int i = 1; i <=n; i++) {
    	  for (int j = 1; j <=i; j++) {
    		  
    		  System.out.print(i +" ");
			
		}
    	  System.out.println();
		
	}
		
	}



	private static void patterns3(int n) {
		// TODO Auto-generated method stub
		
		for (int i = 0; i <= n; i++) {
			for(int j=1;j<=n-i+1; j++){
				System.out.print("* ");
			}
			
			System.out.println();
		}
		
	}



	private static void patterns2(int n) {
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
				
				
			}
			System.out.println();
		}
		


		
	}



	private static void pattern1(int n) {
		
		for (int i = 1; i <=n; i++) {
			for(int j=1;j<=n;j++) {
				
				System.out.print(" * ");
				
			}
			
			System.out.println();
			
		}
		
		
		
		
		
		
	}

	
}
