package aditya;

public class ForLoop {
	public static void main(String[] args) {
		System.out.println("************even number");
		
		for(int i=1;i<=20;i++)
		{	if(i%2==0)
			{
			System.out.println(i);
			}
		}
		System.out.println("**********reverse even number");
		for(int i=20;i>0;i--)
		{
			if(i%2==0)
				System.out.println(i);//this also correct without bracket in if
		}
		System.out.println("**********odd number");
		for(int i=1;i<=20;i++)
		{
			if (i%2!=0)
			System.out.println(i);
		}
	   System.out.println("***********reverse odd number");
	   for(int i=20;i>=1;i--) 
	   {
		   if(i%2!=0)
			   System.out.println(i);
	   }
		System.out.println("*************TABLE");
		int n=5;
		for (int i=1;i<=10;i++)
		{
			System.out.println(n+"*"+i+"="+n*i);
		}
		System.out.println("**********REVERSE TABLE");
		for(int i=10;i>=1;i--) 
		{
			System.out.println(n+"*"+i+"="+n*i);
		}
			System.out.println("***I THINK FOR LOOP COMPLETED***");
		
		
		
		
	}

}
