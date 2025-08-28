package aditya;

import java.util.Scanner;

public class ContructorAbsent {
	/*   void add(int a,int b) {
		int c = a+b;
		System.out.println(c);
	}
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter first number");
		int a=s.nextInt();
		System.out.println("enter second number");
		int b = s.nextInt();
		ContructorAbsent x = new ContructorAbsent();
		x.add(a,b);    */
 
 
 //  SIR GIVEN QUESTION FOR 4 METHOD

 /*    public class ContructorAbsent {
	void add(int a,int b) {
		int c = a+b;
		System.out.println(c);
	}
	void sub(int a,int b) {
		int c=a-b;
		System.out.println(c);
	}
	void mul(int a,int b) {
		int c=a*b;
		System.out.println(c);
	}
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter first number");
		int a=s.nextInt();
		System.out.println("enter second number");
		int b = s.nextInt();
		ContructorAbsent x = new ContructorAbsent();
		x.add(a,b);
 
		x.sub(a,b);
		x.mul(a,b);
        x.div(a,b);
	}
	void div (int a,int b) {
		int c =a/b;
		System.out.println(c);
	}    */

// new questin for dynamic pattern
  
  int i,j;
    void pattern(int a,int b)
    {
    	for (i=1;i<=a;i++)
    	{
    		for(j=1;j<=b;j++)
    		{
    			if(i==1||j==b||i==j)  // here i,j changes ..user different pattern
    			{
    				System.out.print("* ");
    			}
    			else
    			{
    				System.out.print("  ");
    				
    			}
    		}
    	System.out.println();
    	}
    }
    	public static void main(String []args) {
    		Scanner s= new Scanner(System.in);
    		System.out.println("enter no. of rows");
    		int a = s.nextInt();
    		System.out.println("enter no. of columns");
    		int b =s.nextInt();
    		ContructorAbsent x =new ContructorAbsent();
    		x.pattern(a,b);
    	}
    
    }
      