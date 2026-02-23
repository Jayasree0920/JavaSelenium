package collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class HashSetDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Set<String> hs = new HashSet<String>();
		
		//List<String> hs = new ArrayList<String>();
		
		hs.add("Apple");
		hs.add("Banana");
		hs.add("grape");
		hs.add("Kiwi");
		System.out.println("size is " +hs.size());
		
	
		
		hs.add("Apple");
		hs.add("Banana");
		hs.add("grape");
		hs.add("Kiwi");
		
		System.out.println("size is " +hs.size());
		
		System.out.println(hs);
		//for each loop
		for(String temp :hs) {
			System.out.println(temp);
			}
		
		
		Iterator<String> it = hs.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		
	}

}
