
public class Exception_throws {	
	
/*	

    //  throws is used to propogate the exception  from a method to a method called.
    //  .....throws can be used with methods and constructor as well.
public static void main(String [] args) {
	System.out.println("****************************** throws");
	
		throws_throw adi=new throws_throw();
			try {
				adi.div();
			}
		
			catch(ArithmeticException e) {
				e.printStackTrace();
			}

// e.printStackTrace(); will return the exception name,exception reason and line.
// and the return type is void,so we no need to print it because the method will
// not return any data.		& e.getmessage() is return the reason of exception..& reurn type string.	


	
	
}

        void div()// throws ArithmeticException    then also answer same...
        {
        	System.out.println(10/0);
        }


}                                                              */

	
public static void main(String[] args) {
	
	System.out.println("************* throws");
	 System.out.println(" E X A M P L E  ");
	 
	 	Exception_throws adi=new Exception_throws();
	 	
	 	try {
	 		adi.div();
	 		}
	 	catch(ArithmeticException e)
	 		{
	 		e.printStackTrace();
	 		}
	 	
	 	
	 	try {
	 		adi.array();
	 		}
	 	catch(ArrayIndexOutOfBoundsException e)
	 		{
	 		e.printStackTrace();        // yes showing exception name ,reason,line als.
	 		}
	 	
	 	
	 	try {
	 		adi.sleep();
	 		}
	 	catch(InterruptedException e)
	 		{
	 		e.printStackTrace();             
	 		}
	System.out.println("*************** till   throws"); 	
	 	
	 	
	 	
	 
}	

	   void div() throws ArithmeticException   // if not write   throws ArithmeticException
	   {										// then also working same.
		   System.out.println(10/0);
	   }
	   
	   int []a= {2,6,4,66,33};
	   void array() throws ArrayIndexOutOfBoundsException    //  if not write   throws ArrayIndexOutOfBoundsException
	   {                                                           // then also working same.
		   System.out.println(a[100]);
	   }
	   void sleep() throws InterruptedException   // if void sleep() ,then shows error.	                            
	   {                                          //Unhandled exception type InterruptedException
		   for(int i=1;i<=5;i++)
		   {
			   System.out.println(i);
			   Thread.sleep(1000);
		   }
	   }
	
	
	
}	
	
	
	






















	
	