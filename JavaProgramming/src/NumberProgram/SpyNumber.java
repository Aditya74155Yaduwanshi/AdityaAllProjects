package NumberProgram;

import java.util.Scanner;

public class SpyNumber {

//  write a java program to chech whether the given number is Spy Number or Not?
	//	spy number===(sum of digit= product of digit)
	
	      public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);  //s.close(); to close import scanner class.
		System.out.println("enter the number");
		int number=s.nextInt();
		int actualnumber=number;
		int sum=0,mul=1;
		while(number>0)
		{
			int d =number%10;
			sum = sum+d;
			mul= mul *d;
			number=number/10;
		}
	
		
			
/*       OR
  
 
  	while(number>0)	
	{
			int d =number%10;
			mul= mul *d;
			number=number/10;
		
		while(number>0)	
			{
				int e =number%10;
				sum = sum+e;
				number=number/10;
			}
		
		}	                      */
		
			
		if(sum==mul)
		{
			System.out.println(actualnumber+" is a Spy number");
		}
		else
		{
			System.out.println("its not a SpyNumber");
		}
			
			
			
		}
	
		
		
		
	}	
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

