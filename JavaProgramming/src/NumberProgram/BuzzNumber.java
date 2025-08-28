package NumberProgram;

import java.util.Scanner;

public class BuzzNumber {
//  last digit divide is 7 or divisible by 7..
	public static void main(String[] args) {
		Scanner s =new Scanner(System.in);
		System.out.println("enter the number");
		int number=s.nextInt();
		if(number%7==0 ||number%10==7)
		{
			System.out.println("number is buzz no.");
			}
		else
		{
		System.out.println("not buzz number");
	}
}
}