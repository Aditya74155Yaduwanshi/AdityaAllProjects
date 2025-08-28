package aditya;

public class BratherQuestion {
	public static void main(String[] args) {
		for (int i=1;i<=5;i++)
		{  
			for(int j=1;j<=4;j++) 
			{
				System.out.print("* ");
				
			}
			System.out.println();
			  for(int k=1;k<=i;k++)
			  {
				  System.out.print(" ");
			  } 
		}	 
	System.out.println("$$$$$$$$ TRYIED");// DIDNT GOT THIS LOGIC 
	                                          // i.e COMMENT THIS LINE.
	
	// now got it ....after 5 space..se next pattern start karega dii wala$$$.
	// AND RAHUL sir told...dont use for loop for spaces its not efficient way
	//...in class further topic we will see what tu USE**$$.
		for(int i=0;i<5;i++)
		{
			
			
			for(int j=0;j<5;j++) 
			{
				System.out.print("*");
			}
			System.out.println();
			for(int k=0;k<i+1;k++)
			 {
				System.out.print(" ");
			}
			
		}  
		
		
		
		
		
		
		
		for (int i=1;i<=5;i++)
		{  
			for(int j=1;j<=4;j++) 
			{
				System.out.print("* ");
		
		
			}
		  System.out.println();
		  if(i==2) {
			  
		  
		  System.out.print(" ");
		 
		  }
            if(i==3||i==4) {
			  
			  
			  System.out.print("   ");
			 
			  }
       
              
		}
		
		

		
		
		
		
	}	
	}	
	
	


