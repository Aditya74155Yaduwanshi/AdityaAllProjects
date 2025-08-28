package NumberProgram;

import java.util.Scanner;

public class DigitsSum {
	public static void main(String[] args) {
		
		//  write a java program to sum the digits present in the given number.	
		
		
		Scanner s = new Scanner(System.in);
		System.out.println("entr the Number");
		int number= s.nextInt();
		int sum=0;
		while(number>0)
		{                       
		int d=number%10;	//(( if we have to fetch last 2 digit 
		                         //  then instead of 10 write 100.
		sum=sum+d;
		number=number/10;	
			
		}
		
		System.out.println(sum);
		
	}


	
	
	
	
	
}
