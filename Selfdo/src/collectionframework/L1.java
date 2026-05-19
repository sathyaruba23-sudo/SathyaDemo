package collectionframework;

import java.util.ArrayList;

public class L1 {
	public static void main(String[] args) {
		ArrayList<String> l = new ArrayList<>();
		l.add("Apple");
		l.add("Mango");
		l.add("Orange");
		l.add("Grapes");
		System.out.println(l);
		
		l.remove(3);
		System.out.println(l);
		
		System.out.println(l.get(2));
		
		for(String m:l) {
			System.out.println(m);
		}
		
		
	}

}
