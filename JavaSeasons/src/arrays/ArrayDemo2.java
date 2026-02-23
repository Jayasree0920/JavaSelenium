package arrays;

public class ArrayDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
//		int[] b = new int[10];
//		double[]c = new double[10];
//		long[]d = new long[10];
//		String[] S = new String[10];
		
		int[][] a =  new int [2][3];
		
		System.out.println("no of rows :"+a.length);
		System.out.println("no of elements in a row" +a[0].length);
		
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				System.out.print(a[i][j] +"\t");
				
			}
			System.out.println();
		}
		
		a[0][0]=10;
		a[0][1]=20;
		a[0][2]=30;
		
		a[1][0]=10;
		a[1][1]=20;
		a[1][2]=30;
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<=2;j++) {
				System.out.print(a[i][j] +"\t");
				
			}
			System.out.println();
		}
		
	}

}
