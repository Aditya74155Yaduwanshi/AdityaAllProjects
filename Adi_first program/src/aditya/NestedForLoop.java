package aditya;

public class NestedForLoop {
 public static void main(String []args) {
	 
	 System.out.println("     ROW star pattern");
	 for(int i=1;i<=3;i++)
	 {
		 for(int j=1;j<=3;j++)
		 {
			 System.out.println("*");
		 }
	 }
	 System.out.println("     LINEAR star pattern");
	 System.out.println(        );
	 
	int n=3;
	 for(int i=1;i<=n;i++)
	 {
		 for(int j=1;j<=n;j++)
		 {
			 System.out.print("*");
		 }
	 }  System.out.println("      "); //FOR NEXT LINE
	    System.out.println(        ); //FOR NEXT LINE
	    
	    
	 System.out.println(" SIR GETTING PATTERN");
	 int m=9;
	 for(int i=1;i<=m;i++)
	 {
		 for(int j=1;j<=m;j++)
		 {
			 System.out.print("*");
		 }
		 System.out.println("*");
	 }
	 System.out.println(" adi random PATTERN");
	 int o=9;
	 for(int i=1;i<=o;i++)
	 {
		 for(int j=1;j<=o;j++)
		 {
			 System.out.print(j);
		 }
		 System.out.println("  ADI FOCUS");
	 }
	 
	 System.out.println("NOW DIFFICULT PATTERN,, IN NOTES FIRST THEN IN LAPTOP");
	 
	 
	 int p=5;
	 for(int i=1;i<=p;i++)
	 {
		 for(int j=1;j<=p;j++)
		 {
			 if(i==1||j==1||i==p||j==p)
			 {
				 System.out.print("*  ");
			 }
			 else
			 {
				 System.out.print("   ");
			 }
		 }  
		 System.out.println();
	 }  
	 System.out.println("*****PATTER **********");
	  int a=5;
  for(int i=1;i<=a;i++)
	  {
		  for(int j=1;j<=a;j++)
  {
		  //System.out.print("*&$$$$$$$$$$$$ ");
			  if(j==1||i==a||i==j)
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
	 System.out.println("******PATTERN****");
	 
	 for(int i=1;i<=a;i++)
	  {
		  for(int j=1;j<=a;j++)
 {
		  
			  if(j==a||i==1||i==j)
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
	 System.out.println("*******PATTERN*****");
	 
	 for(int i=1;i<=a;i++)
	  {
		  for(int j=1;j<=a;j++)
 {
		 
			  if(i+j==a+1||i==j)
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
	 System.out.println("*******PATTERN******");
	 for(int i=1;i<=a;i++)
	 {
		 for(int j=1;j<=a;j++)
		 {
			 if(i==1||j==1||i==5||j==5||i==j||i+j==a+1)
			     {
				 System.out.print("*  ");
				 }
			 else
			 {
				 System.out.print("   ");
			 }
		 }
		 System.out.println();
	 }
	 System.out.println("  QUESTION chuchuchu IN 2 LOOPS (NOT 3 LOOPS***");
	 for(int i=1;i<=5;i++)
	 {
		 for(int j=1;j<=5;j++)
		 {
			 if(i>=j)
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
	
	 System.out.println("   QUESTION (NEXT) chuchuchu IN 2 LOOPS (NOT 3 LOOPS***");
	 for(int i=1;i<=5;i++)
	 {
		 for(int j=1;j<=5;j++)
		 {
			 if(i+j>=a+1)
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
	 
	 
	 
	 System.out.println("######    HOMEWORK QUESTION  ######");
	  for(int i=1;i<=a;i++) 
	  {
              for(int j=1;j<=a;j++)   
              {
            	  if(i==1||j==1||i==j)
            	  {System.out.print("* ");
            	  }
            	  else
            	  {
            		  System.out.print("  ");
            		  
            	  }
              }
            System.out.println();		  
	  }
	 System.out.println("  2nd H.W QUESTION   ");
	  for(int i=1;i<=a;i++) 
	  {
              for(int j=1;j<=a;j++)   
              {
            	  if(i==a||j==1||i+j==a+1)
            	  {System.out.print("* ");
            	  }
            	  else
            	  {
            		  System.out.print("  ");
            		  
            	  }
              }
            System.out.println();		  
	  }
	  
	  System.out.println("  3rd H.W QUESTION   ");
	  for(int i=1;i<=a;i++) 
	  {
              for(int j=1;j<=a;j++)   
              {
            	  if(i==a||j==a||i==j)
            	  {System.out.print("* ");
            	  }
            	  else
            	  {
            		  System.out.print("  ");
            		  
            	  }
              }
            System.out.println();		  
	  }
	  
	  System.out.println("  4th H.W QUESTION   ");
	  for(int i=1;i<=a;i++) 
	  {
              for(int j=1;j<=a;j++)   
              {
            	  if(i==a||j==1||i==j)
            	  {System.out.print("* ");
            	  }
            	  else
            	  {
            		  System.out.print("  ");
            		  
            	  }
              }
            System.out.println();		  
	  }
	  
	  System.out.println("  5th H.W QUESTION   ");
	  for(int i=1;i<=a;i++) 
	  {
              for(int j=1;j<=a;j++)   
              {
            	  if(i==1||j==a||i==j)
            	  {System.out.print("* ");
            	  }
            	  else
            	  {
            		  System.out.print("  ");
            		  
            	  }
              }
            System.out.println();		  
	  }
	  
	  System.out.println("  6th H.W QUESTION   ");
	  for(int i=1;i<=a;i++) 
	  {
              for(int j=1;j<=a;j++)   
              {
            	  if(i==a||j==a||i+j==a+1)
            	  {System.out.print("* ");
            	  }
            	  else
            	  {
            		  System.out.print("  ");
            		  
            	  }
              }
            System.out.println();		  
	  }
	  
	  System.out.println("  7th H.W QUESTION   ");
	  for(int i=1;i<=a;i++) 
	  {
              for(int j=1;j<=a;j++)   
              {
            	  if(i==1||j==1||i+j==a+1)
            	  {System.out.print("* ");
            	  }
            	  else
            	  {
            		  System.out.print("  ");
            		  
            	  }
              }
            System.out.println();		  
	  }
	  
	  System.out.println("  8th H.W QUESTION   ");
	  for(int i=1;i<=a;i++) 
	  {
              for(int j=1;j<=a;j++)   
              {
            	  if(i==a||j==a||i==j)
            	  {System.out.print("* ");
            	  }
            	  else
            	  {
            		  System.out.print("  ");
            		  
            	  }
              }
            System.out.println();		  
	  }
	  
	  System.out.println();// FOR LINE SPACE
	  System.out.println("  9th H.W QUESTION chuchuchu IN 2 LOOPS (NOT 3 LOOPS)  ");
	  System.out.println("***CHANGES IN ROW i.e i CONDITION changes***");
	  for(int i=1;i<=a;i++) 
	  {
              for(int j=1;j<=a;j++)   
              {
            	  if(i%2==0)
            	  {System.out.print("1 ");
            	  }
            	  else
            	  {
            		  System.out.print("0 ");
            		  
            	  }  
              }
            System.out.println();		  
	  }
	  // OR OTHER METHOD
	  System.out.println(         );// FOR SPACE LINE
	  System.out.println("  OTHER WAY TO SOLVE THIS..100 WAYS ....   ");
	  System.out.println(" ADI---NOT RECOMMENDED this until last option ");
	  for(int i=1;i<=a;i++) 
	  {
              for(int j=1;j<=a;j++)   
              {
            	  if(i==1||i==3||i==5)
            	  {System.out.print("0 ");
            	  }
            	  else
            	  {
            		  System.out.print("1 ");
            		  
            	  }  
              }
            System.out.println();		  
	  }
	  
	  
          System.out.println();//FOR  LINE SPACE
	  System.out.println("  10th H.W QUESTION with concept  ");
	  System.out.println("******CHANGES IN COLUMN i.e j CONDITION changes");
	  for(int i=1;i<=a;i++) 
	  {
              for(int j=1;j<=a;j++)   
              {
            	  if(j%2!=0)
            	//  if(j==1||j==5||j==3) NOT RECOMMENDED---ADI
            			  
            	  {System.out.print("1 ");
            	  }
            	  else
            	  {
            		  System.out.print("0 ");
            		  
            	  }  
              }
            System.out.println();		  
	  }
	  
	      System.out.println(" NEW PATTERN ...not efficient ADI this your method ");
	      for(int i=1;i<=4;i++) 
		  {
	              for(int j=1;j<=4;j++)   
	              {
	            	  if(i%2!=0)
	            	  {
	            			  
	            	  System.out.print("0 ");
	            	  }
	            	  else if(i==2)
	            	  {
	            		  System.out.print("2 ");
	            		  
	            	  } 
	            	  else
	            	  {
	            		  System.out.print("4 ");
	            	  }
	              }
	            System.out.println();		  
		  }
	      System.out.println("  WITH SIR METHOD more efficient then ADI  ");
	      for(int i=1;i<=4;i++) 
		  {
	              for(int j=1;j<=4;j++)   
	              {
	            	  if(i%2==0)
	            	  {
	            			  
	            	  System.out.print( i+" " );
	            	  }
	            	  
	            	  else
	            	  {
	            		  System.out.print("0 ");
	            	  }
	              }
	            System.out.println();		  
		  }
	        
	      System.out.println("   ADI DONE with understanding SIR concept  ");
	      for(int i=1;i<=4;i++) 
		  {
	              for(int j=1;j<=4;j++)   
	              {
	            	  if(i%2!=0)
	            	  {
	            			  
	            	  System.out.print(i+" ");
	            	  }
	            	  else 
	            	  {
	            		  System.out.print(j+" ");
	            		  
	      
	            	  }
	              }
	            System.out.println();		  
		  }
	      System.out.println("   pattern   GOOD ADI  ");
	      for(int i=1;i<=4;i++) 
		  {
	              for(int j=1;j<=4;j++)   
	              {
	            	  if(j%2==0)// ALSO BY j%2==1 or j%2!=0 both same..AND DO i to j.           	  
	            		  {
	            			  
	            	  System.out.print(i+" ");
	            	  }
	            	  else 
	            	  {
	            		  System.out.print(j+" ");
	            		  
	      
	            	  }
	              }
	            System.out.println();		  
		  }
	  
/*	//  System.out.println("*****  I THINK NESTED FOR LOOP COMPLETED *******");
	  
	  //    I DIDNT GET THAT AND IN 12SEC AND REVERSE IN 15 SEC..
	  //    ...see in 25nov2023 notes 1st and 2nd question.
	      for(int i=1;i<=5;i++) 
		  {
	              for(int j=1;j<=9;j++)   
	              {
	            	 if(j<j*2)
	            	 {
	            		 System.out.print("*");
	            	 }
	            	 else {
	            		 System.out.print(" ");
	            	 }
	              }
	            System.out.println();		  
		  }
	              */
	      
	      
	      
	      
	      
	  }
 }


