package exceptions;

public class ExceptionsDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int x=10;
		int y= 0;
		
		try {
		System.out.println(x/y);
		}
		
		catch(Exception e) //not prefered to give Exception pls specify the exact exception
		//in this instead of Exception give Arthimetic Exception
		{
			System.out.println("pls assign non -zero value");
			
		}
		
		System.out.println("End of Program");
		
	}

}
