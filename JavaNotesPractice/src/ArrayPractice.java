 import java.util.Scanner;

public class ArrayPractice { 
	public static void main(String [] args) 
	{
		int []a= {1,2,3,4,5,6,7,8};
		for(int i =0;i<=a.length-1;i++)
		{
			System.out.println(a[i]);
		}
		
		String[]b= {"ankit","adi","aman","raman"};
		for(int i =0;i<=b.length-1;i++)
		{
			System.out.println(b[i]);
		}
		
		System.out.println("****************************");
		String c="aditya";
		
		for(int i =0;i<=c.length()-1;i++)
		{
			System.out.println(c.charAt(i));
		}  
		for (int j=c.length()-1;j>=0;j--) {
				System.out.println(c.charAt(j));
		}
		
		
		
		
		
		                                       //int []q= {1,2,3,4};
		int []d = new int[5];                       //int []d = new int[q.length*2];
		d[0]=10; d[1]=20; d[2]=30; d[3]=40; d[4]=50;
		
		for(int i =0;i<=d.length-1;i++)
		{
			System.out.println(d[i]);
		}
		System.out.println("*******************************");
	
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int e= s.nextInt();
//		int[] f= new int[e];  
//		String[] f = new String[e];
//		double[] f =new double[e];
        char[] f= new char[e];          //means f array of e size.
		
		for(int i=0;i<=f.length-1;i++)
		{
			System.out.println("enter the value of array");
			
//			f[i]=s.nextInt();
//    		f[i]=s.next();
//	    	f[i]=s.nextDouble();
			f[i]=s.next().charAt(2);      //**************//
            //here ,char mai store any datatype becauuse 1st store in string 
			//then take it as a charAt index position value.
			
		}
		
		
		for(int i =0;i<=f.length-1;i++)
		{
			System.out.println(f[i]);
		}
		
	
		s.close();      
		
	}                                     
}

