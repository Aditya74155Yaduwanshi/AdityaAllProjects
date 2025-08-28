import java.util.HashSet;
import java.util.TreeSet;

public class Collection____Set {
     public static void main(String [] args) {
    	 System.out.println("           S   E   T    ");
    	 System.out.println();
    	 
 System.out.println("*** HashSet & LinkedHashset both are same..little diff. in theory *** ");  	 
    	 
    	 HashSet hs=new HashSet();
    	 	hs.add(10);
    	 	hs.add(10);
    	 	hs.add(23);
    	 	hs.add(103);
    	 	hs.add(10);
    	 	hs.add(10);               // because duplicate not allowed ,,,,dont show error
    	 	hs.add(10);             //  but...dont do repeatation in output..	
    	 	hs.add(10);
    	 	hs.add("adity");
    	 System.out.println(hs);   // O/P--[23, 103, 10, adity]

    	System.out.println(hs.hashCode());   //  some numerical value.
    	System.out.println(hs.equals(hs));   //true
    	  
    	
    		// if comment all ,values added to hashset hs ...or make new empty one....then    	
    		HashSet hsnull=new HashSet();
    	System.out.println(hsnull.hashCode());   //0
    		hsnull.add(null);
    	System.out.println(hsnull.hashCode());   // also O/P-- 0
    		hsnull.add("2222");
    	System.out.println(hsnull.hashCode());   // some hashcode vale...
    		//..***....but for integer its same  ..addition of integer (not count duplicate)..
    	 
 System.out.println();   	 
 System.out.println("**********   T  r  e  e     S  e  t  ****homogeneous******");   	 
    	 
    	TreeSet ts =new TreeSet();
    	 	ts.add(10);
    	 	ts.add(20);
    	 	ts.add(13);
    	 	ts.add(253);
    	 	ts.add(50);
    	 	ts.add(10);   // if write duplicate then dont show error..but not repeat in output.
    	 	ts.add(05);
    	 System.out.println(ts);
    	 System.out.println(" done implicitly compareTo()..to get ascending order");
    	 for(Object adi :ts) {
    		 System.out.println(adi);           
    	 }
    	 
    	System.out.println("        practice tracing in pen paper mode "); 
    	TreeSet ts2 = new TreeSet();
    		ts2.add("aditya");
    		ts2.add("ankit");
    		ts2.add("mom");
    		ts2.add("Dad");
    		ts2.add("dad");
    		ts2.add("Ankit");
    		ts2.add("ANKIT");
    	 System.out.println(ts2);
    	 System.out.println("** first all uppercase then lowercase because of ASCII value ");
    	 System.out.println(" because uppercase value is smaller than lowercase.** ");
    	 
    	 TreeSet ts3 = new TreeSet();
    	 	ts3.add('s');
 			ts3.add('a');
 			ts3.add('A');
 			ts3.add('S');
 			ts3.add('a');
 			ts3.add('A');              //duplicate..not take as output
    	 System.out.println(ts3);
    	 
  System.out.println();  	 
  System.out.println();  	 
  System.out.println("***  ForEachLoop   WrapperClass   Generics  *** ");   	 
  
  /*  for( Datatype new variable : variable of Array/Collection )
        {
            sysou( new variable );
        }                                            */
  
  		int []a= {1,2,44,55,6,7,8,73};
  			for(int adi : a)               // if write double..then its widening no error ..it convert.
  			{									
  				System.out.println(adi);
  			}
  			System.out.println();          // or
  			System.out.println("  forEach loop same as for loop ..i.e.both output is of same format line by line");
  			for(int i=0;i<=a.length-1;i++) {             
  				System.out.println(a[i]);
  			}
  			
  System.out.println();
  		double[]b= {33,44.45,54.4,33,22.11};
  			for(double adi:b) {        // but..if write int then error ..cannot convert implicitly
  				System.out.println(adi);
  			}
  
  
  System.out.println();
  		String[]c= {"adi","ankit","mom","dad"};
  		for(String adi : c) {
  			System.out.println(adi);
  		}
  		
  System.out.println();		
  System.out.println(" ***  now use same forEach loop for collection");
  System.out.println(" see what happen in datatype...then That's why WRAPPER GLASS made ***");
  		
  		TreeSet tree=new TreeSet();
  		tree.add(10);
  		tree.add(20);
  	//	tree.add("adi");  error
  		tree.add(40);
  		tree.add(50);
  	//	System.out.println(tree);  normal..
  		
  	//	for(int adi:tree) { // Type mismatch: cannot convert from element type Object to int
  	//	for (Integer adi: tree) { //Type mismatch: cannot convert from element type Object to Integer
  		for (Object adi: tree) {
  		System.out.println(adi);         // because in collection no concept of primitive datatype
  			                           // all are acts as an Object...therefore write Object.
  		}
  		
  		
  		
  System.out.println();		
  System.out.println();		
  System.out.println("***  COMPARABLE  INTERFACE IN NEW CLASS ***");		
  		
  		
  		
  		
  		
  		
  
  
  
     }
}
