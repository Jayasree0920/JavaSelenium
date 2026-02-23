package searchingandsorting;

public class LinearSearch {

	public static void main(String[] args) {

		int[] arr= {8,90,45,67,43,23};
		
	int index =linearSearch(arr,67);
	
	if(index>=0) {
		System.out.println("array found at Index" +index);
	}
	else if(index== -1){
		System.out.println("element not found");
	}
	else {
		System.out.println("array is empty");
	}
		

	}

	private static int linearSearch(int[] arr, int Target) {

		if(arr.length ==0) {
			return -2;
		}
		for (int i = 0; i < arr.length; i++) {
			
			if(arr[i]==Target)
			{
				return i;
			}
			
		}
		return -1;

		
	}

}
