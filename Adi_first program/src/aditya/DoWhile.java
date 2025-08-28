package aditya;

public class DoWhile {
	public static void main(String[] args) {
		int i=1;
 	System.out.println("*******counting");
		do {
			System.out.println(i);
			i++;
		} while(i<=5);
		System.out.println("*******reverse counting");
		int j=5;
		do {
			System.out.println(j);
			j--;
		}while(j>=1);
	 
//	Adi do
   /*      System.out.println("*******even number");
        int k=1;
        do { 
    
                  	System.out.println(k);
        	         
        	
        	        k++;
           }while( k%2==0); */
		
		// with sir help
	System.out.println("*******even no");
	
	int k=1;
		do {
			if(k%2==0)
			{
				System.out.println(k);
			}
			k++;  //ye he toh main hai where give updation inside or outside
		}while(k<=20);
		System.out.println("*******reverse even number");
		int l=20;
		do {
			if(l%2==0)
			{
				System.out.println(l);
			}
			l--;
			
		}while(l>0);
		System.out.println("********odd number");
		int m=1;
		do {
			if(m%2!=0)
			{System.out.println(m);}
			m++;
		}while (m<=20);
		System.out.println("*********reverse odd number");
		int n=20;
		do {
			if(n%2!=0)
			{System.out.println(n);}
			n--;
		}while(n>=0);
		
		System.out.println("table reverse student in copy");
		System.out.println("********TABLE by adi  ");
		int s=5; i=1;
		 do
		 {
            System.out.println(s+"*"+i+"="+s*i);		
		     i++;
		 }while(i<=10);
		 
		 System.out.println();
		 
		 
		 
		 
		 
		 
}
}