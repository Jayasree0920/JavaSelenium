package collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HashSetDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Set<String> hs = new HashSet<String>();
		
		//List<String> hs = new ArrayList<String>();
		
		System.out.println("size is " +hs.size());
		
		hs.add("Apple");
	//	System.out.println("Apple".hashCode()%16);
		hs.add("Banana");
	//	System.out.println("Banana".hashCode()%16);
		
		hs.add("grape");
	//	System.out.println("grape".hashCode()%16);
		hs.add("Kiwi");
	//	System.out.println("Kiwi".hashCode()%16);
		
		System.out.println("size is " +hs.size());
		
		hs.add("Apple");
		hs.add("Banana");
		hs.add("grape");
		hs.add("Kiwi");
		
		System.out.println("size is " +hs.size());
		
		System.out.println(hs);
	}

}
