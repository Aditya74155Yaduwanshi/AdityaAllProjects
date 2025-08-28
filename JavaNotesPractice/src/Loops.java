
public class Loops {
	public static void main(String [] args) {
	
	/*	for(int a =1;a<=5;a++)
	{
		System.out.println(a);
	}

		// even no 1 to 20
		for(int a =1;a<=20;a++)
		{
			if(a%2==0) 
			{
		     System.out.println(a);
			}
		}
		
		
		// reverse odd no.
		for(int a=20;a>=0;a--)
		{
			if(a%2!=0)
			{
			 System.out.println(a);
			}
		}
		
		
		// for multiplication table
		int n =6;
		for(int a =1;a<=10;a++)
		{
		 System.out.println(n+"*"+a+"="+n*a);
		}
		
		//or from 6 to 10 tables
		int m;
		for(m=6;m<=10;m++)
			
		{	
			System.out.println("now table of"+ " "+m);
		for(int a =1;a<=10;a++)
		{
		 System.out.println(m+"*"+a+"="+m*a);
		}
		
		}
		
		// while loop.....even no.
		int a =1;
		while (a<=20)
		{
			if(a%2==0)
			{
			System.out.println(a);
			//a++; yaha nhi its wrong
			}a++;
		}
		
		//do while ...odd no.
		int b =1;
		do
		{   if(b%2==1) {
			System.out.println(b);}
			b++;
		}while(b<=20);                            */
		
		//*************PATTERNS*******
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				System.out.print(" *");
			}System.out.println();
		}
		
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if (i==5 ||j==5||i+j==6)
				{
				System.out.print(" *");
				}
				else
				{
					System.out.print("  ");
				}
			}System.out.println();
		}
		
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if (i==5 ||j==1||i==j)
				{
				System.out.print(" *");
				}
				else
				{
					System.out.print("  ");
				}
			}System.out.println();
		}
		
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if (i==1||j==5||i==j)
				{
				System.out.print(" *");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if (i+j==6||i==j)
				{
				System.out.print(" *");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if (i>=j)
				{
				System.out.print(" *");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if (i<=j)
				{
				System.out.print(" *");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if (i+j<=6)
				{
				System.out.print(" *");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
		
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if (i+j>=6)
				{
				System.out.print(" *");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=4;j++) 
			{
			if(i%2==0)	
			{System.out.print(" 1");}
			else {System.out.print(" 0");}
			}System.out.println();
		}
		
		
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=4;j++) 
			{
			if(j%2!=1)	
			{System.out.print(" 1");}
			else {System.out.print(" 0");}
			}System.out.println();
		}
		
		
		
		for (int i=1;i<=4;i++)
		{
			for(int j=1;j<=4;j++)
			{
				//System.out.print(" "+j+i);
				System.out.print(" "+j);
			}
			System.out.println();
		}
		
		
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=4;j++)
		    {
				if (i%2==1)	
				System.out.print(" "+i);
				else
				System.out.print(" "+j);	
			}
		System.out.println();
		}
		
		
		
		
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5*2-1;j++)
			{
			   if(i+j>=6 && j-i<=4)
				System.out.print(" *");  
			   else
			   {
				   System.out.print("  ");
			   }
			}
			System.out.println();
		}
		
		
		for(int i=5;i>=1;i--)
		{
			for(int j=1;j<=5*2-1;j++)
			{
			   if(i+j>=6 && j-i<=4)
				System.out.print(" *");  
			   else
			   {
				   System.out.print("  ");
			   }
			}
			System.out.println();
		}
		
		
		
   System.out.println("*******************************************");	
		
		for(int i=1;i>=1;i--)
		{
			for(int j=1;j<=5*2-1;j++)
			{
			   if(i+j>=6 && j-i<=4)
				System.out.print(" *");  
			   else
			   {
				   System.out.print("  ");
			   }
			}
			System.out.println();
		}
		
		
		for(int i=2;i>=1;i--)
		{
			for(int j=1;j<=5*2-1;j++)
			{
			   if(i+j>=6 && j-i<=4)
				System.out.print(" *");  
			   else
			   {
				   System.out.print("  ");
			   }
			}
			System.out.println();
		}
		
		for(int i=3;i>=1;i--)
		{
			for(int j=1;j<=5*2-1;j++)
			{
			   if(i+j>=6 && j-i<=4)
				System.out.print(" *");  
			   else
			   {
				   System.out.print("  ");
			   }
			}
			System.out.println();
		}
		
		for(int i=4;i>=1;i--)
		{
			for(int j=1;j<=5*2-1;j++)
			{
			   if(i+j>=6 && j-i<=4)
				System.out.print(" *");  
			   else
			   {
				   System.out.print("  ");
			   }
			}
			System.out.println();
		}
		
		for(int i=5;i>=1;i--)
		{
			for(int j=1;j<=5*2-1;j++)
			{
			   if(i+j>=6 && j-i<=4)
				System.out.print(" *");  
			   else
			   {
				   System.out.print("  ");
			   }
			}
			System.out.println();
		}
		
		for(int i=6;i>=1;i--)
		{
			for(int j=1;j<=5*2-1;j++)
			{
			   if(i+j>=6 && j-i<=4)
				System.out.print(" *");  
			   else
			   {
				   System.out.print("  ");
			   }
			}
			System.out.println();
		}
		
		for(int i=7;i>=1;i--)
		{
			for(int j=1;j<=5*2-1;j++)
			{
			   if(i+j>=6 && j-i<=4)
				System.out.print(" *");  
			   else
			   {
				   System.out.print("  ");
			   }
			}
			System.out.println();
		}
		
System.out.println("*******************************************************");		

for(int i=1;i<=7;i++)
{
	for(int j=1;j<=5*2-1;j++)
	{
	   if(i+j>=6 && j-i<=4)
		System.out.print(" *");  
	   else
	   {
		   System.out.print("  ");
	   }
	}
	System.out.println();
}

for(int i=1;i<=6;i++)
{
	for(int j=1;j<=5*2-1;j++)
	{
	   if(i+j>=6 && j-i<=4)
		System.out.print(" *");  
	   else
	   {
		   System.out.print("  ");
	   }
	}
	System.out.println();
}


for(int i=1;i<=5;i++)
{
	for(int j=1;j<=5*2-1;j++)
	{
	   if(i+j>=6 && j-i<=4)
		System.out.print(" *");  
	   else
	   {
		   System.out.print("  ");
	   }
	}
	System.out.println();
}

for(int i=1;i<=4;i++)
{
	for(int j=1;j<=5*2-1;j++)
	{
	   if(i+j>=6 && j-i<=4)
		System.out.print(" *");  
	   else
	   {
		   System.out.print("  ");
	   }
	}
	System.out.println();
}

for(int i=1;i<=3;i++)
{
	for(int j=1;j<=5*2-1;j++)
	{
	   if(i+j>=6 && j-i<=4)
		System.out.print(" *");  
	   else
	   {
		   System.out.print("  ");
	   }
	}
	System.out.println();
}

for(int i=1;i<=2;i++)
{
	for(int j=1;j<=5*2-1;j++)
	{
	   if(i+j>=6 && j-i<=4)
		System.out.print(" *");  
	   else
	   {
		   System.out.print("  ");
	   }
	}
	System.out.println();
}

for(int i=1;i<=1;i++)
{
	for(int j=1;j<=5*2-1;j++)
	{
	   if(i+j>=6 && j-i<=4)
		System.out.print(" *");  
	   else
	   {
		   System.out.print("  ");
	   }
	}
	System.out.println();
}
	
		
}
}