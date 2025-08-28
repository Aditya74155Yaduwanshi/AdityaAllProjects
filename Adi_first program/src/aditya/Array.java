package aditya;

public class Array {
	public static void main(String[] args)
	{
		
	System.out.println(Array.sum(1.25, 2.6));
		
		
		
		int a[] = { 6, 3, 4, 9, 7, 8,3,2,3,4 };
		for (int i = 0; i < a.length; i++)
		{
			if (a[i] == 3) 
			{
				a[i] = 20;
			}
			System.out.println(a[i]);
		}
	}
	static float sum(float a, float b) {
		return a;
	}
	
	 static double sum(double a, double b) {
		return  (int) b;
	}
}
