
public class StringPractice {
	
	public static void main(String [] args)
	{
		String a ="JaVa iS A Data STructure lanGUage";
		String b = new String("AdITya NoW alSO U caN follow 2diGIT rule");
		String c ="aditya now also u can follow 2digit rule";
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		
		System.out.println("*****************");
		System.out.println(a.length());
		System.out.println(a.toUpperCase());
		System.out.println(b.toLowerCase());
	
		System.out.println("*****************");
		System.out.println(a.startsWith("java"));
		System.out.println(a.startsWith("JaVa"));    //startsWith() ..case sensitive hai.
		System.out.println(a.startsWith("iS"));
	
		System.out.println("*****************");
		System.out.println(b.endsWith("rule"));
		System.out.println(b.endsWith("Rule"));
		System.out.println(b.endsWith("caN"));
	
		System.out.println("*****************");
		System.out.println(c.contains("also"));
		System.out.println(c.contains("Data"));
		System.out.println(a.concat("so learn it"));
		System.out.println(b.concat("   focus"));
		
		
		System.out.println("*******************");
		System.out.println(c.charAt(29));
	//	System.out.println(c.charAt(123));          //java.lang.StringIndexOutOfBoundsException
		System.out.println(c.indexOf("2"));
		System.out.println(c.indexOf("d"));         // indexOf()--first time appear.
		System.out.println(c.lastIndexOf("d"));
		System.out.println(c.lastIndexOf("now"));
		System.out.println(c.lastIndexOf("Z"));        //not exception---result is -1.
			
		System.out.println("*******************");
		System.out.println(a.substring(2));
		System.out.println(a.substring(2,4));
        System.out.println(a.equals(c));
		System.out.println(b.equals(c));
		System.out.println(b.equalsIgnoreCase(c));
		
		System.out.println("*******************");
		System.out.println(a.replace(" ",""));
		System.out.println(a.trim());
		
		System.out.println("****** REVERSE A STRING another method*************");
		
		String str = "hello";
		String reverse ="";
		int length = str.length();
		for (int i = 0; i < length; i++) {
		    System.out.println( reverse =   str.charAt(i) + reverse); //remove sopln
		}
		System.out.println(reverse);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
