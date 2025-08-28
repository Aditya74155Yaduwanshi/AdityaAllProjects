package aditya;

public class Aaaaaa {
	
	public static void main(String[] args) {
	/*	String a="he is the person who is responsible ...";
		String [] b= {"he","is","the","person","who","is","reponsible"};
	
		int count=1;
		for(int i =0;i<=b.length-1;i++)
		{
			for(int j=i+1;j<=b.length-1;j++)
			{
			if(b[i]==b[j])
			{
				count++;
			System.out.print(b[i]+"---"+count +"  times repeated");
			}
			}
			System.out.println();
		}*/
		
		
		
		String a="aditya";
		         //System.out.println(a.length());
		int count=1;
    	for(int i=0;i<=a.length()-1;i++)
		{
		for(int j=i+1;j<a.length();j++)
		{
		if(a.charAt(i)==a.charAt(j))
		{
			count=count+1;
			System.out.println(a.charAt(i)+"---"+count+" times repeat");
		}
		}
		}
		
		
		
		
		
		
		
		
	}

}
