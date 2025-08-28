import java.util.HashMap;
import java.util.Map;

public class Collection____Map {
	public static void main(String []args) {
		
		System.out.println("**** all TreeMap ,HashMap ,LinkedHashmap same(Ingeneral process*) ****");
	
		System.out.println(" TreeMap--use for Ascending order");
		System.out.println(" LinkedHashMap-- use for Insertion order");
		System.out.println(" HashMap-- use for Random order ");
	    System.out.println();
	    System.out.println();
	    
	    
	HashMap<String,Integer> map=new HashMap();  //  ( != integer )
	  //	map.add  ---wrong
		map.put("adi", 100);
		map.put("ankit", 30000000);
		map.put("mou", 25000000);
		map.put("adi", 100000000);        // duplicate not allowed. BUT VALUE UPDATE..******************
		map.put("Aditya", 99999999);
	
//	for(Map.Entry adi: Map.entrySet())  .....wrong
		for(Map.Entry adi: map.entrySet())
		{
		System.out.println(adi.getKey()+" "+adi.getValue());
		}
	
	
	}
}
