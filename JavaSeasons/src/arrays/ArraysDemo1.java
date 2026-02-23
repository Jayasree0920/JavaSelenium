package arrays;

public class ArraysDemo1 {

	public static void main(String[] args) {

     int[ ] a= {10,20,30,40,50,60,70,80,90,100};
     
     System.out.println(a[0]);
     System.out.println(a[0]);
     System.out.println(a[0]);
     System.out.println(a[0]);
     System.out.println(a[0]);
     System.out.println(a[0]);
     System.out.println(a[0]);
     System.out.println(a[0]);
     
     System.out.println(a.length);
     
     for(int i=0;i<a.length;i++) {
    	 
    	 System.out.println(a[i]);
     }
     //for each loop in array
     for(int num : a) {
    	 System.out.println(num);
     }
    	 

	}

}
