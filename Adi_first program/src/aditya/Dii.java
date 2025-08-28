package aditya;

public class Dii {
	public static void main(String []args) {
		
		for (int i=1;i<=10;i++)
		{ 
			for(int j=1;j<=10;j++)
			{
				if(i==1||i==10||j==1||j==10||i%3==1||j%3==1)
					{
					System.out.print("  | ");
					}
				else
				{
					System.out.print("    ");
				}
					
			}
		
           System.out.println();	
           System.out.println();
           //System.out.println();
		} 
		
	}
	

}
