package TreeeeComparable;

import java.util.TreeSet;

public class SortCar {
	public static void main(String[] args) {
		car C1=new car(11000);
		car C2=new car(13000);
		car C3=new car(15000);
		
		TreeSet<car> t=new TreeSet();
		t.add(C1);
		t.add(C3);
		t.add(C2);
		
	System.out.println(t);
		// or 
	for(car adi:t) {
		System.out.println(adi);
	}	
		
	}

}
