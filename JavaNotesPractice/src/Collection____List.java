import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class Collection____List {
	public static void main(String []args)
	{
		System.out.println("|||||||    L      I      S      T   ||||||| ");
		System.out.println();
		
System.out.println("***********  A R R A Y    L I S T  ***********");		
		ArrayList al =new ArrayList();
		   al.add(10);
		   al.add("hello");
		   al.add(10.63);
		   al.add('a');
		   al.add(null);
		   al.add(true);
		   System.out.println(al);
		   for(Object adi: al) {
			   System.out.println(adi);
		   		}
System.out.println("****************************************");		
		 ArrayList al2=new ArrayList(5);
		   al2.add(10);
		   al2.add("hello");       // by default 10...but we change..
		   al2.add(10.63);         // doesnt mean its become fixed
		   						   // incremental apply there...	
		   al2.add("hello");
		   al2.add(10.63);
		   al2.add('a');

		   al2.add("hello");
		   al2.add(10.63);
		   al2.add('a');
		
		   System.out.println(al2);
		
System.out.println();		
System.out.println("***********  V E C T O R  ***********");		
		Vector v=new Vector();
			v.add(v);   // output--[(this Collection)]
		System.out.println(v.size());      // O/P-- 1..because till here size is 1.
		
			v.add("adi");
			v.add('A');
			v.add(17);             // Vector same as ArrayList...except storage & theory.
			v.add(19.33);
			v.add(false);
			v.add(null);
			v.add('A');            // it allows duplicate also.
		System.out.println(v);

System.out.println();
System.out.println("*** Methode in collection ***");

			System.out.println(v.size());         //8 ( != index ).
			System.out.println(al.get(3)); 
			System.out.println(v.indexOf('A'));     //2
			System.out.println(v.indexOf(4));            // -1  ....because dont have value 4...remember take arg as value not index.
			System.out.println(v.lastIndexOf('A')); //7			

			System.out.println(v.contains('a'));   //false
			System.out.println(al.contains(10.6));    //false
			System.out.println(al.contains(10.63));   //true
			
			Vector voo =new Vector();
			System.out.println(v.isEmpty());          //false
			System.out.println(voo.isEmpty());        //true    ...dont take value or index in argument.

			
			Vector vclear=new Vector();        		
			vclear.add("adi");
			vclear.add('A');
			vclear.add(17);             
		
			System.out.println(vclear);            // O/P--[adi, A, 17]
			vclear.clear();  //sysou not applyied ...&...dont take value or index in argument.
			System.out.println(vclear);            // O/P---[]....every value clear.

	
			System.out.println(v);    //  [(this Collection), adi, A, 17, 19.33, false, null, A]
			System.out.println(v.remove(50.33));   // false.. because dont have this value in vector.
			System.out.println(v.remove(3));       // O/P--17....means 17  remove..
			System.out.println(v);   //  [(this Collection), adi, A, 19.33, false, null, A]
			System.out.println(v.remove(19.33));   // O/P--true...means 19.33 remove
			System.out.println(v);   //  [(this Collection), adi, A, false, null, A]
			
			System.out.println();
			System.out.println(al);  // [10, hello, 10.63, a, null, true]
			System.out.println(al.set(1, "bye"));          // O/P--hello...means hello replaced..
			System.out.println(al);  // [10, bye, 10.63, a, null, true]
			       // delete previous value & add new one.
			
			//also
		//	System.out.println(al.set(1, v));
		//	System.out.println(al);// [10, [(this Collection), adi, A, false, null, A], 10.63, a, null, true]
			System.out.println(al);  // // [10, bye, 10.63, a, null, true]..come back to normal.
			
			System.out.println();
			System.out.println(v);  // [(this Collection), adi, A, false, null, A]
			v.add(2, 5454545);   // sysou....error............& if v.add(5454554)..then normal add..
			System.out.println(v);  // [(this Collection), adi, 5454545, A, false, null, A]
				// dont delete previous index value .....it added..i.e.Shifting Process takes place.
			
System.out.println();
System.out.println("*** Collection methods ENDS acc. to coaching ***");
System.out.println();		
			
System.out.println("  and fetch it using for loop");
			for(int i=0;i<=al.size()-1;i++) {
				System.out.println(al.get(i));            // reverse... same..& all i practised.
				}

System.out.println("  and fetch it using for EACH loop");		
			for(Object adi :al) {
			//	System.out.println(al);   ...for each concept at very last.
				System.out.println(adi);
				
			}
System.out.println("  and fetch it using directly by list object");			
			System.out.println(al);
			
			
			
			
System.out.println();			
System.out.println();
System.out.println("*********** L I N K E D    L I S T    ***********");			
System.out.println();			
			
		LinkedList ll=new LinkedList();
			ll.add(67);
			ll.add("same methods as other arraylist & vector.."
		+ "only change in storage(no wasteage)..&shifting operation & store in nodes.");
			System.out.println(ll);
			
			
			
			
	System.out.println();		
			System.out.println("           L I S T   F I N I S H E D     ");
			
			
	}
}
