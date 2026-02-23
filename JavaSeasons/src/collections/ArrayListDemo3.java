package collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<String> names= new ArrayList<String>();

		names.add("jaya");
		names.add("jayas");
		names.add("jayasree");
		names.add("jayareeeeee");
		
		System.out.println(names);
		
		for(int i=0;i<names.size();i++) {
			System.out.println(names.get(i));
		}
		
	}

}
