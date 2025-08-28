package NumberProgram;

import java.util.Scanner;



// writ a java program to print odd numbers in between the range
//eg==(1---10)


public class OddRangeScanner {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);

		
		System.out.println("enter starting value");
		int start= s.nextInt();
		System.out.println("enter the ending value");
		int end = s.nextInt();
		for(int i=start;i<=end;i++)
		{
			if(i%2!=0)
			{
				System.out.println(i+" is an odd number");
			}
		}
	
}
}