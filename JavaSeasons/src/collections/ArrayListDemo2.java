package collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<Integer> num= new ArrayList<Integer>();

		num.add(1);
		num.add(2);
		num.add(3);
		num.add(4);
		
		
		System.out.println(num);
		
		for(int i=0;i<num.size();i++) {
			System.out.println(num.get(i));
		}
		
	}

}
