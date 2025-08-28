package StaflexxTC;

import java.util.HashMap;
import java.util.Map;

public class roughwork {
	public static void main(String[] args) {
		String day="Thu";
		Map<String,String> map =new HashMap();
		map.put("Mon", "0");
		map.put("Tue", "1");
		map.put("Wed", "2");
		map.put("Thu", "3");
		map.put("Fri", "4");
		map.put("Sat", "5");
		map.put("Sun", "6");
		System.out.println(map.get(day));
	}

}
