package TreeeeeeComparator;

import java.util.TreeSet;

public class SortLaptop {
	public static void main(String[] args) {
		laptop l1=new laptop(10000);
		laptop l2=new laptop(14000);
		laptop l3=new laptop(10000);
		laptop l4=new laptop(50);
		
		SortByCost aaa = new SortByCost();
		TreeSet<laptop> t1=new TreeSet(aaa);
	//	aaa.add(l1);   wrong
		t1.add(l4);
		t1.add(l2);
		t1.add(l1);
		t1.add(l3);
		
		for(laptop aaaddiii: t1) {
			System.out.println(aaaddiii);
		}
		
	}

}
