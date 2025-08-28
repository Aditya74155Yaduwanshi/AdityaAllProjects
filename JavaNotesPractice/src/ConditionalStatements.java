
public class ConditionalStatements {
	public static void main(String [] args) {
		
		
		System.out.println("adi");
		byte a =20;                        
		int b = a;                          //    widening--byte to int
		System.out.println(b);
		byte c=(byte)b;                    // narrowing --int to byte
		System.out.println(c);
		
		int d =20;
		String e=(d>29) ? "d is greater " : "d id smaller";    //ternary operator
		System.out.println(e);
		
// f is positive or negative number(if and if else)		
		
	    int f= -14;
		if(f>0)
		{System.out.println(f);}
			else 
			{System.out.println("aa");
			}
		
// highest of three no.	.....else if	
	if(a>d && a>f)	
	{System.out.println("a is greater");}	
	else if(d>f)	
	{System.out.println("d is greater");}	
	else
	{System.out.println("f is greater");}	
		
		
// m.no and password verify.....nested if
	int mno = 123; int pass=244;
	if(mno==123)	
	{ 
		if(pass==2112344)
		{
			System.out.println("login successfully");
		}
		else
		{
		System.out.println("pass is invalid");	
		}
	}
	else 
	{System.out.println("mno is invalid");}
		
		
		
// switch statement
	int choice= 66; // or char choice = 'B';
	    switch(choice)
	{
		 case 66 : System.out.println("choose BJP");
		 break;
		 case 65 : System.out.println("choose congress");
	     break;
		 default: System.out.println("none");
		 
	}
		
		
	}

}
