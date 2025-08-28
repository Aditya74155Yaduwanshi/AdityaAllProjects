package aditya;
// 01 feb 2024
public class Part1Java {

	public static void main (String []args) {
		
		// HELLO PROGRAM
//	System.out .println("hello java");
		
		
		// PRINT VS PRINTLN
//		System.out.print();
//   	System.out.println();
		
		
		// NORMAL ARITHMATIC
//		int a=10;
//		int b=40;
//		int c=0;
//		System.out.println(a+b);
//		System.out.println(a-b);
//		System.out.println(a*b);
//		System.out.println(a/b);
//		System.out.println(a%b);
//		System.out.println(a+c);
//	//	System.out.println(a/c);  // java.lang.ArithmeticException: / by zero
//	//	System.out.println(a%c);  // java.lang.ArithmeticException: / by zero
//	    System.out.println(c/a);
//		System.out.println(c%b);
//		System.out.println(a*c);
		
		
		//  PRIMITIVE TYPE CASTING
//		byte a =2;
//		short b=4;
//		int c=17;       
//		long d=5464L;
//		float f=17f;
//		int g =b;
//		//int e=d;    //Type mismatch: cannot convert from long to int
//         int e = (int)d;    // therefore type cast operator use.
//		System.out.println( d);
//		System.out.println( g);
//		System.out.println( f);
//		System.out.println(e );
		
		
		//OPERATORS--
		
//       System.out.println(10+20+"hi"+30+'c'+20 +'$'+"&"-10)	;	//arithmatic
       //IF MINUS (-)=== The operator - is undefined for the argument type(s) String, int

//				int a=10; int b=11;		//UNARY OPERATOR PRE & POST.
//		System.out.println(++a + ++b + a++ + b++);  // CORRECT ANSWER IS 46.
		
//		        int a=21; int b=20;   //COMPARISON OPERATOR.
//	//	int c =a++ + b++ < --b + ++b - a-- + b++ ; //change int to boolean
//	//	System.out.println(c);  // Type mismatch: cannot convert from boolean to int
//   //    because we use (<,>) its comparison operator and return boolean.
//		        boolean c =a++ + b++ < --b + ++b - a-- + b++ ; 
//		    		System.out.println(c);    // CORRECT ANSWER IS false
		
//		int a=10;int b=11; int c=13;int d=14;    //LOGICAL OPERATOR
//		// it also return boolean so int nahi write boolean.
//		boolean e= d--+c-->b--||b+++c--<b++&&d--+c++>b++||--d+--a<b+++b--;// no space it recognize.
//		System.out.println(e);    //CORRECT ANSWER IS true.
		
//		int age=28;  // TERNARY OPERATORR
//		//int b= (age>18)? "eligible":"not eligible";//type mismatch not convert string to int.
//		int b=(age>18)? 11 : 22;
//		System.out.println(b); //ANSWER IS 11..i.e=true conition.
//		String c=(age>18)?"eligible true":"not eligible false";//***String != string..***
//		System.out.println(c);
		
//		int a =10;   //COMPPOUND ASSIGNING OPERATOR
//		////int a += 10; System.out.println(a);  // WRONG WRITING or SYNTAX.
//		a += 10;   // or a= a+10;  != int a = a=10;  //wrong...duplicate local variable.
//		System.out.println(a); // or                //20
//		       ///   System.out.println(a += 10);                //30
//		a -= 10;  System.out.println(a);            //10
//		a *= 10;  System.out.println(a);            //100
//		a %= 10;  System.out.println(a);            //0
//		a /= 10;  System.out.println(a);            //0   take updated value
		   
		
		
		// CONDITIONAL STATEMENTS(not loop)
		
		
//		int a = 22;             // SIMPLE IF
//		if (a>0)
//		{
//			System.out.println(a +" is positive"); }
			
		
//		int a = -22;             // IF ELSE
//		if(a<0)
//		{
//			System.out.println(a+" is negative" );
//		}
//		else
//		{
//			System.out.println(a+" is positive");
//		}
		
		
//		 int a=10; int b= 20; int c =28;   //ELSE IF LADDER
//		 if(a>b && a>c)
//		 {
//			 System.out.println(a+"is greatest");
//		 }
//		 else if(b>c)
//		 {
//			 System.out.println(b+" is greater");
//		 }	
//		 else 
//		 {
//			 System.out.println(c+" is greater among three");
//		 }
		 
		 
//		 int mno=1245; String name="ankit"; //NESTED IF
//		 if(mno ==1245)    //$ String mai "ankit" != ankit..
//		 {
//			 if(name == "aditya") // correct username is aditya.
//			 {
//				 System.out.println(name +"is accepted");   
//			 }   // REMEMBER give == not =.....(( **************** ))
//		 	     //  otherwise shows error== cannot convert from String to boolean.
//			 else 
//			 {
//				 System.out.println(name+" is wrong  username");
//			 }
//		 }
//			 else
//			 {
//				 System.out.println(mno+" is wrong");
//			 }
		 
		 
//		 int a= 'C';    // SWITCH(variable name) CASE..
//		 switch (a)
//		 {
//		 case 65 :System.out.println( "hi") ;
//	              break;
//		 case 67 : System.out.println(" bye") ;   // so many concepts change a value.
//		 
//		 case 'd'  : System.out.println("adi");
//		             break;
//		 default :System.out.println(a +" hello");
//		 }
		 
		 
//           ********LOOP CONCEPT**********		 
//		 for(int i =1;i<=10;i++)    // and REVERSE also
//		 {
		//	 if (i%2==0)
		//	 {
		//		 System.out.println(i);   //even and odd
		//	 }
			 
//			 System.out.println();
//		 }
		 
		
//		 int i =3;          // WHILE LOOP
//		 while(i<=13)
//		 {
//			System.out.println(i) ;
//			  ;
//		 }
		 
//		 int i=2;          // DO WHILE LOOP
//		 do {
//			 System.out.println(i);
//			 i++;
//		 }while(i<=21);
		 
		// nested for loop	 
		  
//		for (int i=1;i<=5;i++)
//		{
//			for(int j=1;j<=5;j++)
//			{
//				System.out.print(" *");
//			}
//			System.out.println();
//		}
		
//		for (int i=1;i<=5;i++)
//			{
//		      for(int j=1;j<=5;j++)
//		        if (j%2==1)
//		        {
//				System.out.print(" 0");		
//				}
//			else {
//				System.out.print(" 1" );
//			}
//		System.out.println();
//			}
		
//		for (int i=1;i<=5;i++)
//		{
//	       for(int j=1;j<=5;j++)
//		     if (i%2==0)                    //THERE ARE SO MANY PATTERNS
//       	{                               // JUST UNDERSTAND CONCEPT.
//			System.out.print(" "+i);		
//			}
//		else {
//			System.out.print(" 1" );
//		}
//	System.out.println();
//		}
		
		
		
//		for (int i=1;i<=5;i++)
//		{
//			for(int j=1;j<=5;j++)
//			{
//				if (i%2==1)
//				{
//				System.out.print(" *");
//				}
//				else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println();
//		}
		
//		for (int i=1;i<=5;i++)
//		{
//			for(int j=1;j<=5;j++)
//			{
//				if(i+j<=6)     //(i+j>= 6)
//				{
//				System.out.print(" *");
//				}
//				else {
//					System.out.print("  ");
//				}
//			}
//			System.out.println();
//		}
		
//		for (int i=1;i<=5;i++)
//		{
//			for(int j=1;j<=5;j++)
//			{
//				if (i<=j)          //(i>=j)     
//				{
//				System.out.print(" *");
//				}
//				else {
//					System.out.print("  ");
//				}
//			}
//			System.out.println();
//		}
		
//		int n=5;
//		for (int i=n;i>=1;i--)          // (int i=1;i<=n;i++)     for reverse order. 
//		{
//			for(int j=n*2 -1;j>=1;j--)       //  (int j=1;j<=n*2 -1;j++)
//			{
//				if(i+j>=n+1 && j-i<=n-1)
//				{
//					System.out.print(" *");
//				}
//			else
//		      	{
//				System.out.print("  ");
//			    }
//			
//			}
//			System.out.println();
//		}
		
		
	*******PART 1 of JAVA HAS BEEN COMPLETED*******
		
		
		 	
	}
	}
