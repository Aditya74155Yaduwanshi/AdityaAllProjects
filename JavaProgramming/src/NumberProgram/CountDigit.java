package NumberProgram;

import java.util.Scanner;

public class CountDigit {
public static void main(String[] args) {
		
		//  write a java program to count the digits present in the given number.	
		
		
		Scanner s = new Scanner(System.in);
		System.out.println("entr the Number");
		int number= s.nextInt();
		int count=0;
		while(number>0)
		{                       // DO TRACING YOU UNDERSTAND.
			
		count++;
		number=number/10;	
			
		}
		
		System.out.println(count);
		
	}

}

	
	

