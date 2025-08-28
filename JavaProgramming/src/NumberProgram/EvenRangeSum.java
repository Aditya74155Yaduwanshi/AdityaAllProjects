package NumberProgram;

import java.util.Scanner;

public class EvenRangeSum {

	//write a java program to get some of the even numbers in
			//between the range
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);

		
		System.out.println("enter starting value");
		int start= s.nextInt();
		System.out.println("enter the ending value");
		int end = s.nextInt();
		
		int sum=0;   // we have to declare it outside for loop.i know why.
		for(int i=start;i<=end;i++)
		{
			if(i%2==0)
			{
				sum=sum+i;
			}
		}
	System.out.println("sum of even number in range is "+sum);
	
	}
	
}
