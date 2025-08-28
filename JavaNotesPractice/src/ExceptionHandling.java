

public class ExceptionHandling { 
	public static void main(String [] args) {
		
		System.out.println("******************** try catch block*************************");
		System.out.println(10+20);
		System.out.println(20-10);
  //    System.out.println(10/0);
		try
		{
			//System.out.println(10+2);
			System.out.println(10/0);                   //critical line..AFTER THIS CATCH BLOCK EXECUTE
			System.out.println(10+200);  //NOT EXECUTE              
		}
			                                                
		catch(ArithmeticException e)
		{
			    //System.out.println(10+20);
				System.out.println("this is ArithmaticException");
				//System.out.println(10+20);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("this is ArrayIndexOutOfBoundsException ");
			
		}
		
		System.out.println(10-20);
		
		
		System.out.println("********************** NESTED try catch block***********************");
		
		
		int[]a = {10,20,30,40,50};
		
		System.out.println(a[4]);
//		System.out.println(a[200]);
//		System.out.println(10/0);
		
		try
		{
//			System.out.println(a[200]);      // not write here,write after nested catch block
			//because after critical line it will go to catch block and our nested block will not execute
			try
			{
				System.out.println(10/0);
			}
			catch(ArithmeticException e)
			{
				System.out.println(e.getMessage());
			}
			
			System.out.println(a[200]);        //correct write here..now nested execute
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println(e.getMessage());         //e.getMessage--reason why exception
		}
		
		
		System.out.println(10-20);
		
		
		// e.printStackTrace(); will return the exception name,exception reason and line.
		// and the return type is void,so we no need to print it because the method will
		// not return any data.		& e.getmessage() is return the reason of exception..& reurn type string.	


	
		
     	System.out.println("**************** finally block  ");                                           
/*		System.out.println(1000+2111);
		try
		{                                       
			System.out.println(9+80);
		}
		finally{
			System.out.println("hii");
			System.out.println("hh");       // in a program we have a exception and we are 
		}                                   // not handling it,still if we want to print few blocks
		                                    // of codes we will go for finally block.
		                                    // It execute compalsorily whether we have
		                                    // exception or not..
		System.out.println(1000+2111);		// to write finally block we have to write try block prior/before it.
		try
		{                                       
			System.out.println(10/0);
		}
		finally{
			System.out.println("hii");
			System.out.println("hh");
		}                                                */

System.out.println();     	
System.out.println("****************************** throws in new seperate class");

System.out.println();
System.out.println("************************** Checked Exception");

		for(int i=1;i<=5;i++) 
		{
			System.out.println(i);
//				Thread.sleep(2000); o/p-- Unhandled exception type InterruptedException
				try {
					Thread.sleep(2000);
					}
					catch(InterruptedException e)
						{
							e.printStackTrace();
						}
		}			

		
		
		
		
		
		
		
		
		
		
		
	}
}




















     	
     	
     	
	
				
	