package ProgrammingJava;

public class Star_Pattern {

	public static void main(String [] args) {
			
		
		
		
		int n= 5;
		
		
		
		
		
		System.out.println("  1st pattern");
    
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				if(i==n || j==1)
				{
					System.out.print(" *");
				}
				else
				{
					System.out.print("  ");
				}
			}System.out.println();
		}
		
		System.out.println("*** 1 ************************************************");
		
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				if(i==1 || j==n)
				{
					System.out.print(" *");
				}
				else
				{
					System.out.print("  ");
				}
			}System.out.println();
		}
		
		System.out.println("** 2 **************************************************");
		
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				if(i==1 || i==n || j==1 || j==n)
				{
					System.out.print(" *");
				}
				else
				{
					System.out.print("  ");
				}
			}System.out.println();
		}
		
		System.out.println("*** 3 **************************************************");
		
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
			if(i==1 || j==n ||i==j) {	
			System.out.print(" *");
			}
			else {
			System.out.print("  ");	
			}
			}System.out.println();
		}
		
		System.out.println("*** 4 ***************************************************");
		
		for (int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				if(i==n || j==1 ||i==j)
					System.out.print(" *");
				else
					System.out.print("  ");
			}System.out.println();
		}
		
		System.out.println("*** 5 **************************************************");
		
		for(int i=1;i<=n;++i) {
			for(int j=1;j<=n;j++) {
				if(i==1 || j==1 || i+j==n+1) 
					System.out.print(" *");
	//				System.out.println("AAAAAAAAAaaaaaa");}
				else 
					System.out.print("  ");
	//			here no syntax error
			}System.out.println();
		}
		
		System.out.println("*** 6 **************************************************");
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==n||j==n||i+j==n+1)
					System.out.print(" *");
				else
					System.out.print("  ");
			}System.out.println();
		}
		
		System.out.println("*** 7 ***************************************************");
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i>=j) {
					System.out.print(" *");
				}
				else {
					System.out.print("  ");
				}		
			}System.out.println();
		}
		
		System.out.println("*** 8 **************************************************");
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i<=j)
				System.out.print(" *");
				else
				System.out.print("  ");
				
			}System.out.println();
		}
		
		System.out.println("*** 9 **************************************************");
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i+j>=n+1)
					System.out.print(" *");
				else
					System.out.print("  ");
			}System.out.println();			
		}
		
		System.out.println("*** 10 *************************************************");
		
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i+j<=n+1)
				System.out.print(" *");	
				else
				System.out.print("  ");
			}System.out.println();
		}
		
		System.out.println("*** 11 ************************************************");
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n*2-1;j++) {
				if(i+j>=n+1 && j-i<=n-1) 
					System.out.print(" *");
					else
					System.out.print("  ");				
			}System.out.println();
		}

		System.out.println("*** 11th hollow ************************************************");
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n*2-1;j++) {
				if(i+j==n+1 || i==n || j-i==n-1) 
					System.out.print(" *");
					else
					System.out.print("  ");				
			}System.out.println();
		}
		
		System.out.println("*** 12 *************************************************");
		
		for(int i=n;i>=1;i--) {
			for(int j=1;j<=n*2-1;j++) {
				if(i+j>=n+1 && j-i<=n-1)
					System.out.print(" *");
				else
					System.out.print("  ");
			}System.out.println();
		}
		
		
		System.out.println("*** 12th hollow *************************************************");
		
		for(int i=n;i>=1;i--) {
			for(int j=1;j<=n*2-1;j++) {
				if(i+j==n+1 || i==n || j-i==n-1)
					System.out.print(" *");
				else
					System.out.print("  ");
			}System.out.println();
		}
		
		System.out.println("*** 13 *************************************************");
		
		int a=-n;
		for(int i=1;i<=n*2-1;i++) {
			a++;									// adi logic
			for(int j=1;j<=n;j++) {
				if(i<=n) {
				if(i>=j) {
					System.out.print(" *");
				}
				else
					System.out.print("  ");
				}
				
				if(i>n) {
					if(i-a*2>=j) { 					 // adi logic
					System.out.print(" *");
				}
				else
					System.out.print("  ");
				}
			}
			System.out.println();
		
		}
		
		     System.out.println("*****  N O R M A L   W A Y   ******");
		
		for(int i=1;i<=n*2-1;i++) {
			for(int j=1;j<=n;j++) {
				if(i>=j && i+j<=n+1)
					System.out.print(" *");
				else
					System.out.print("  ");
				
			}System.out.println();
			
		}
	     System.out.println("*****  C O R R E C T   W A Y (got it penpaper)  ******");
			
			for(int i=1;i<=n*2-1;i++) {
				for(int j=1;j<=n;j++) {
					if(i>=j && i+j<=n*2)
						System.out.print(" *");
					else
						System.out.print("  ");
					
				}System.out.println();
				
			}
		
		System.out.println("*****   hollow------C O R R E C T   W A Y (got it penpaper)  ******");
				
				for(int i=1;i<=n*2-1;i++) {
					for(int j=1;j<=n;j++) {
						if(i==j || j==1 || i+j==n*2)
							System.out.print(" *");
						else
							System.out.print("  ");
						
					}System.out.println();
					
				}
		
		System.out.println("*** 14 CORRECT WAY ************************************");
		
		for(int i=1;i<=n*2-1;i++) {
			for(int j=1;j<=n;j++) {
				if(i+j>=n+1 &&i-j<=n-1)
					System.out.print(" *");
				else
					System.out.print("  ");	
			}System.out.println();
		}
		
		System.out.println("*** 15 *****  adi got it pen paper***********************");
		for(int i=1;i<=n*2-1;i++) {
			for(int j=1;j<=n;j++) {
				if(i+j>=n+1 && i-j<=n-1)
					System.out.print(" *");
				else
					System.out.print("  ");
			}System.out.println();
		}
		
		System.out.println("*** 15 *****  adi got it pen paper***********************");
		for(int i=1;i<=n*2-1;i++) {
			for(int j=1;j<=n;j++) {
				if(i+j==n+1 ||j==n || i-j==n-1)
					System.out.print(" *");
				else
					System.out.print("  ");
			}System.out.println();
		}
		
		
		
		System.out.println("          logic part ---------1 ");
		
		for(int i=1;i<=n*2-1;i++) {
			for(int j=1;j<=n;j++) {
		
				
				if (i>=j) //i+j>=n+1
					System.out.print(" *");
				
				
				
			}System.out.println();
			}
		
		System.out.println("          logic part ---------2 ");
		for(int i=1;i<=n*2-1;i++) {
			for(int j=1;j<=n;j++) {
		
				
				if ( i+j>=n+1 && i-j<=n-1)
					System.out.print(" *");
				else
					System.out.print("  ");
				
				
			}System.out.println();
			}
		
		
//		StringBuffer sb = new StringBuffer("aaamama");
//	//	int sb=11;
//		String aaa= String.valueOf(sb);
//		String aaa= sb.toString();
//		System.out.println(aaa);
//		
		
		
		System.out.println("*** 16  solid diamond ************************************************");
							for(int i=1;i<=n*2-1;i++) {
								for(int j=1;j<=n*2-1;j++) {
									if(i+j>=n+1 && j-i<=n-1 && i+j<=n*3-1 && i-j<=n-1) {
										System.out.print("* ");
									}else {
										System.out.print("  ");
									}
								}
								System.out.println();
							}
		
		
		
		
		System.out.println("*** 17---16th hollow is ************************************************");
							for(int i=1;i<=n*2-1;i++) {
								for(int j=1;j<=n*2-1;j++) {
									if(i+j==n+1||j-i==n-1||i+j==n*3-1||i-j==n-1) {
										System.out.print("* ");
									}else {
										System.out.print("  ");
									}
								}
								System.out.println();
							}
							
		
		System.out.println("*** 18 ************************************************");
							for(int i=1;i<=n*2-1;i++) {
								for(int j=1;j<=n*2-1;j++) {
									if(i>=j && i+j<=n*2 || i<=j && i+j>=n*2) {
										System.out.print("* ");
									}else {
										System.out.print("  ");
									}
								}
								System.out.println();
							}

							
		System.out.println("*** 18.2 ************************************************");
							for(int i=1;i<=n*2-1;i++) {
								for(int j=1;j<=n*2-1;j++) {
									if( (i>=j && i+j>=n*2) || ( i+j<=n*2 && i<=j ) )
									{
										System.out.print("* ");
									}
									else {
										System.out.print("  ");
									}
								}
								System.out.println();
							}

		
		System.out.println("*** 19 ************************************************");
							for(int i=1;i<=n*2-1;i++) {
								for(int j=1;j<=n*2-1;j++) {
									if(i==j || i+j==n*2 || j==1 || j==n*2-1) {
										System.out.print("* ");
									}else {
										System.out.print("  ");
									}
								}
								System.out.println();
							}
												

		System.out.println("*** 20 ************************************************");
							for(int i=1;i<=n;i++) {
								for(int j=1;j<=n*2-1;j++) {
									if(i<=j && j-i<=n-1) {
										System.out.print("* ");
									}else {
										System.out.print("  ");
									}
								}System.out.println();
							}
			

		System.out.println("*** 21 reverse  rhombus************************************************");
		
							for(int i=1;i<=n;i++) {
								for(int j=1;j<=n*2-1;j++) {
									if(i+j<=n*2 && i+j>=n+1) {
										System.out.print("* ");
									}else {
										System.out.print("  ");
									}
								}System.out.println();
							}
							
		

		System.out.println("*** 22 hollow rhombus************************************************");
							for(int i=1;i<=n;i++) {
								for(int j=1;j<=n*2-1;j++) {
									if(i==j || j-i==n-1 ||i==1 && j<=n || i==n && j>=n) {
										System.out.print("* ");
									}else {
										System.out.print("  ");
									}
								}System.out.println();
							}
							
		
		System.out.println("*** 23 ************************************************");
				
							for(int i=1;i<=n;i++) {
								for(int j=1;j<=n*2-1;j++) {
									if(i+j==n*2 || j+i==n+1 ||i==1 && j>=n || i==n && j<=n) {
										System.out.print("* ");
									}else {
										System.out.print("  ");
									}
								}System.out.println();
							}
							
	
							
							
							
							
	}
}






















