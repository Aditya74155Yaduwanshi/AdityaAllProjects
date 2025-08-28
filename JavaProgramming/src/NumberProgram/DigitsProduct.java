package NumberProgram;

import java.util.Scanner;

public class DigitsProduct {
	public static void main(String[] args) {
		int mul=1;
		Scanner s =new Scanner(System.in);
		System.out.println("enter the number");
		int number=s.nextInt();
	
/*		while(number>0)
		{
			int d=number%10;
			mul=mul*d;
			number=number/10;
		}
		 System.out.println(mul);
	}                                */

   do {
	   int d=number%10;
	   mul=mul*d;
	   number=number/10;
	   }while(number>0);
   
    System.out.println(mul);
	
	
	}
}