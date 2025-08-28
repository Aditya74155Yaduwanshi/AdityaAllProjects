package Sales;

import java.util.ArrayList;

import org.testng.Assert;

public class StoringDataLogic {
	public static void main(String[] args) {
		
		ArrayList<String> al=new ArrayList();
		al.add("8");
		al.add("9");
		al.add("adi");
		al.add("ankit");
		
		System.out.println(al.get(0));
		System.out.println(al.get(3));
		System.out.println(al.get(1));
		System.out.println(al.get(2));
		
//		String a= al.get(0);
//		System.out.println(a);

		int sum=Integer.parseInt((String) al.get(0)) + Integer.parseInt((String) al.get(1));
		System.out.println(sum);
		
		Assert.assertEquals(al.get(3), "ankit","this is failed adi ");
		
		Assert.assertEquals(al.get(3), "Ankit");
		//Exception in thread "main" java.lang.AssertionError: expected [Ankit] but found [ankit]

	}

}
