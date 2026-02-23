package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List al= new ArrayList();
		
		System.out.println(al.size());
		
		al.add(10);
		al.add("jaya");
		al.add(90.3);
		al.add(100);
		al.add('k');
		al.add(true);
		
		System.out.println(al.size());
		
		System.out.println(al.get(0));
		System.out.println(al.get(1));
		System.out.println(al.get(2));
		System.out.println(al.get(3));
		System.out.println(al.get(4));
		System.out.println(al.get(5));
		
		for(int i=0; i<al.size();i++) {
			System.out.println(al.get(i));
		}
		
		//for each loop
		for(Object temp :al)
		{
			System.out.println(temp);
		}
		
		System.out.println("using Iterators");
		//using Iterator
	Iterator it = al.iterator();
	while(it.hasNext()) {
		System.out.println(it.next());
	}
	
		
		

	}

}
