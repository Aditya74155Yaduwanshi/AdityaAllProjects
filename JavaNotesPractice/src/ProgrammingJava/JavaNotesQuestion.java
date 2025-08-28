package ProgrammingJava;

import java.util.Scanner;

public class JavaNotesQuestion {
	public static void main (String [] args) {
		      
	       
System.out.println("1)***********to understand doubleloop/Unary concept****");	       
/*	  
	   for(int i=1;i<=2;i++) {
		   for(int j =1;j<=2;j++) {
			   int a=10;  int b=20;
	   		System.out.println(a++); //10,11,12,13....post unary(first write then increase)
	   		System.out.println(++b); //21,22,23,24.....pre unary(first write the increase)
		   }
	   }                                                              */
	       
System.out.println("2)***********to check given no. is even no or not using scanner class");	       
	       
	  Scanner s =new Scanner(System.in) ;    
/*	     System.out.println("enter the number");  
	       int no = s.nextInt();
	       if(no%2==0)
	    	   System.out.println(no +" is even no.");
	       else
	    	   System.out.println(no +" is not an even no.");           */
	       
	
System.out.println("2)***********to prin odd no. in between the range using scanner class");       
/*	       System.out.println("enter the range starting no.");
	      int starting=s.nextInt();
	       System.out.println("enter the range last no.");
	      int last=s.nextInt(); 
	       for(int i=starting;i<=last;i++) {
	    	   if(i%2!=0)
	    		   System.out.println(i);
	       }                                                 */
	       
System.out.println("3)***********to get sum of the even no.'s in b/w the range using scanner class");	       
/*			System.out.println("enter the range starting no.");
			int starting=s.nextInt();
			System.out.println("enter the range last no.");
 			int last=s.nextInt();    
	        int sum=0;
	        	for(int i=starting;i<=last;i++) {
	        		if(i%2==0)
	        		{
	        			 sum=sum+i;
	        		}
	        	}System.out.println(sum);                              */
	       
System.out.println("4)***********to count the digits present in the given no.((using scanner class)");	       
/*	        System.out.println("enter the digit");
            int no=s.nextInt(); 
            int count=0;
	       while(no>0)
	       {
	    	   count++;
	    	   no=no/10;
	       }
	       System.out.println(count);     
	       
//	       for( count=0;no>0;count++) {             //but not after while because it
//	    	                                        // makes no=zero now..therefore get count 0.
//	    	   no=no/10;
//	    	   
//	       }System.out.println(count);                    */
	       
	       
System.out.println("5)***********to get sum of digits present in given no.");	       
/*	       System.out.println("enter the number");
	       int no =s.nextInt();
	       int sum=0;
	       while(no>0)
	       {
	    	                                                // order sequence is imp.
	    	   sum=sum+no%10;
	    	   no=no/10;
	    	   
	       }
	       System.out.println(sum);                        */
	       
	       
System.out.println("6)***********to multiply/product no. of digits present in given no.");		       
	       
 /*   		System.out.println("enter the number");
    		int no =s.nextInt();
	        int mul=1;
	        while(no>0) {
	        	mul=mul*(no%10);      //!= mul*no%10 or == int d=no%10..mul=mul*d;
	        	no=no/10;
	        }
	       System.out.println(mul);                          */
	       

System.out.println("7)***********to check whether the given no is SPY NO or not");	       
//  SPY NO-- If the sum of all the digits is equal to the product of all digits.	       
	       
/*	       System.out.println("enter the number");
	       int no = s.nextInt();
	       int originalno=no;
	       int sum=0; int mul=1;
	       while(no>0) {
	    	   sum=no%10 + sum;              // or int d=no%10;
	    	   mul=no%10*mul;
	    	   no=no/10;
	    	   
	       }
	       if(sum==mul) {
	    	   System.out.println(originalno+ " is a SPY NO.");
	       }
	       else
	    	   System.out.println(originalno +" is not a SPY NO.");         */
	       
	       
	
System.out.println("8)***********to check whether the given no is BUZZ NO or not");	       
// Buzz numbers-- are those numbers that are divisible by seven or end with seven	       
	       
/*			System.out.println("enter the number");
			int no = s.nextInt();
	       if(no%7==0 || no%10==7)
	    	   System.out.println(no+ " is a BUZZ NO.");
	       else
	    	   System.out.println(no + " is not a BUZZ NO.");      */
	      
	       
	       
System.out.println("9)***********to print the multiplication table of given no.");	       
	       
/*     		System.out.println("enter the number");
			int no = s.nextInt();	       
	       for(int i=1;i<=10;i++) {
	    	   System.out.println(no+"*"+i+"="+no*i);
	       }                                                           */
	       
	       
	       
System.out.println("10)***********to print the multiplication table in b/w the range");	       
	       
/*			System.out.println("enter the range begins");
			int begins = s.nextInt();
			System.out.println("enter the range end");
			int end = s.nextInt();
	       for(int no=begins;no<=end;no++) {
	    	   System.out.println("the multiplication table of"+ no+"  is");
	    	   
	    	   for(int i=1;i<=10;i++) {
	    		   System.out.println(no+"*"+i+"="+no*i);
	    	   }
	    	   
	       }                                                         */
	       
System.out.println("11)***********to check whether the given no is NEON NO or not");      
// NEON NO--A neon number is a number where the sum of digits of square of the number 
                       //is equal to the number. eg-no=81-->8+1=9 then 9^2=81..equals      
	       
/*			System.out.println("enter the number");
	       int no=s.nextInt();
	       int sum=0;
	       int mul;
	       int originalNo=no;
	       
	       while(no>0) {
	    	   sum=no%10 +sum;
	    	   no=no/10;
	       }
	       mul= sum*sum;
	         //  if(no==mul) wrong everytime because here no. is 0..become at the end..
	       //.......only way store original no into variable..i.e.originalNo
	       
	       if(originalNo==mul)       // therfore use this
	       System.out.println(originalNo+" is a NEON NO");
	           else
	       System.out.println(originalNo+" is not a NEON NO");            */
	       
	       
System.out.println("12)***********to find the factorial((!=FACTOR)) of a given number");	  
/*			System.out.println("enter the number");
			int no=s.nextInt();
			int factor = 1;
			
		
            while(no>0)
            {
            	factor=no*factor;
            	no--;
            }
            System.out.println(factor);
	//************ OR **********		
			for(int i=no;i>0;i--) {
				factor=no*factor;
			}                                              */
			
	//********* BY SIR ********* 	
System.out.println("13)**((this is factor...i.e till no. come how many divisble by no.{{we include 1 & no. also}}");	
			
/*			System.out.println("enter the number");
			int no=s.nextInt();			//for(int i=1;i<=no;i++)    // or if ask no. of factor i.e counting that also done ..now easy.
					for(int i=no;i>0;i--) {
						if (no%i==0) 
							System.out.println(i);
				}                                                */
				
			
System.out.println("14)***********to find the sum of FACTOR of a given number");

		/*	System.out.println("enter the number");
			int no=s.nextInt();
			int sum=0;
			for(int i=1;i<=no;i++) {
				if(no%i==0)                                 //WRONG
					System.out.println(no);
					sum=no+sum;
			}
			System.out.println(sum);              */   
				
			//******* Also wrong*********

		/*	System.out.println("enter the number");
			int no=s.nextInt();
			int sum=0;
			for(int i=1;i<=no;i++) {
				if(no%i==0)                                 //WRONG---****** imp learning
					System.out.println(i);                  //  THIS MEANS IF(no%i==0)
					sum=sum+i;                              //        { 
			}                                               //             System.out.println(i)
			System.out.println(sum);                        //           }
					                                */      //           sum= sum+i;
		                                  // if not give flower bracket then assume itself only one line 
            //************ CORRECT IS***********

/*			System.out.println("enter the number");
			int no=s.nextInt();
			int sum=0;
			for(int i=1;i<=no;i++) {
				if(no%i==0)               
				{
				//	System.out.println(i);
					sum=sum+i;
				}
			}
                System.out.println(sum);                          */

System.out.println("15)*********** to check whether the given no. is prime no or not");
//System.out.println("**V.GOOD ADI ur logic part is improving...done by 110% by myself new approach");


// ADI---i know if no. divide by 1 and itself no. ,,then its prime no...therefore new logic by practice

          /*  System.out.println("enter the desired no.");
            int no=s.nextInt();
            
            for(int i=2;i<=no-1;i++) {
            	if(no%i==0) { 
            		System.out.println(no+" is not a prime no");          // wrong after 6
            		break;
            	}
            	else {
            		System.out.println("its a prime no.");
            		break;
            	}
            	
            }
            	 
            if( no==2)
            	System.out.println(no+ " is a prime no");
            if( no<=1)
            	System.out.println(no+ " is not a prime no");
 // DELETE BELOW TREE LINES----not useful
 //           System.out.println("checked 2,3,5 are prime no");                  	
//    System.out.println("//break;----only stop..if condition..and execute else part everytime..==.work inside***{break;}***only"
//    		+ "//break;---2nd time in one loop shows \"\"\"\"DEAD CODE\"\"\"\"\"\" error");    	
            	


//**********  NOT GETTING HOW TO PRINT--if its a prime no*********

            System.out.println("enter the desired no.");
            int no=s.nextInt();
            int count=0;//by sir solution help
            
            for(int i=1;i<=no;i++) {
            	if(no%i==0 & i>1 & i<no){ 
            		count=1;// by sir solution help
            		System.out.println(no+" is not a prime no");          
            		break;                                                //WRONG....showing 0 ,1 also prime no.
            	}      
            	}
            	
            	if(count==0 )// by sir solution help
            	{
            		System.out.println(no+" its a prime no.");
            	}
            		                                                                 */
            	
//......********by sir---just copied ************            	
/*								System.out.println("enter the desired no.");
								int no=s.nextInt();
                                int count=0;
                                for(int i=1;i<=no;i++) {
                                	if(no%i==0) {
                                		count++;                                          // 100% WORKING FOR EACH +,-,values all.
                                	}                                                     // 10 min ki cheez mai ..AROUND 2.5 HRS WASTE KRDIYE
                                }                                                         //11:20PM-1:35AM continuos no break...26APRIL2024
                                if(count==2) {
                                	System.out.println("its a prime no.");
                                }
                                else {
                                	System.out.println("not a prime no.");
                                }
                                	
																							*/

System.out.println("16)*********** WAJP to print prime number in between the range");

		/*					int start=4;
							int end=23;
							for(int i=start;i<=end;i++) {
								int count=0;
								for(int j=1;j<=i;j++) {
									if(i%j==0) {
										count++;
									}
								}
								if(count==2) {
									System.out.println(i);
								}
							}										*/

System.out.println("17)*********** WAJP to get sum of the prime number in between the range");

			/*				int start=4;
							int end=11;
							int sum=0;
							for(int i=start;i<=end;i++) {
								int count=0;
								for(int j=1;j<=i;j++) {
									if(i%j==0) {
										count++;
									}
								}
								if(count==2) {
									sum=sum+i;
								}
							}System.out.println(sum);	     */

System.out.println("18)*********** WAJP to print GCD(greatest common factor) in given two number");

						// GCD means-->
	/*						int n=75;
							int n1=90;
							int GCD=0;
							for(int i=1;i<=n && i<=n1;i++)				//*******************************************************************************************************************************************************************************
							{
								if(n%i==0 && n1%i==0) {
									GCD=i;
								}
							}
							System.out.println(GCD);//15
																	*/

System.out.println("19)*********** WAJP to check whether the given number is perfect no. or not");

							//eg perfect no.---6-->1,2,3 & sum=6.
//							int n=6;
		/*					int num=6; int sum=0;
							for(int i=1;i<num;i++) {
								if(num%i==0) {
									sum=sum+i;
								}
							}
							if(num==sum) {
								System.out.println("its a perfect no,");
							}
							else
								System.out.println("its not a perfect no.");
													*/

System.out.println("20)*********** WAJP to check whether the given number is Strong no. or not");
							// i.e n=sum of factorial of digit.
							//Strong no.--i think--5*4*3*2*1=120,4*3*2*1=24,1*1=1,---120+24+1=145 & also i.e.n=145.
			/*				int n=145;
							int sum=0; int copy=n;
							while(n>0) {
								int d=n%10;
								int fact=1;
								for(int i=d;i>=1;i--) {
									fact=fact*i;
								}
								sum=sum+fact;
								n=n/10;
							}
							if(copy==sum) {
								System.out.println("its an perfect no.");
							}else
								System.out.println("its not an perfect no.");
														*/

System.out.println("21)*********** WAJP to find the power inbetween/of n & p.....incomplete/? ");

			// means power of 2 ki power 3 is=8,find by code.
							//int power=1;
		/*					int result=1;
							int n=2; int p=3;
							for(int i=1;i<=p;i++) {
								//power=power*n;
								result=result*n;
							}
							System.out.println(result);
																*/
												
System.out.println("22)*********** WAJP to check whether the given no. is armstrong no. or not");

		/*					int n=153;// digit cube .sum==no. then armstrong no.
							int count=0; int copy=n; 
							int sum=0;   
							while(n>0){
								n=n/10;
								count++;
							}
					//		int sum=0;   here also correct.
							n=copy;
							while(n>0) {
								int d=n%10;
								int pow=1;
								for(int i=1;i<=count;i++) {
									pow=pow*d;
								}
								sum=sum+pow;
								n=n/10;
							}
							if(sum==copy) {
								System.out.println(" its an armstrong no.");
							}
							else
								System.out.println(" its not an armstrong no.");
																*/

System.out.println("23)*********** WAJP to find the square root of the given number");

			/*				boolean flag=false;
							int n=9;
							for(int i=1;i<=n;i++) {
								if(i*i==n) {
									flag=true;
									System.out.println(i+" is the square root of the "+n);
									break;
								}
							}
								if(flag==false) {
									System.out.println(" square root is not found.");
								}
													*/
								
System.out.println("24)*********** WAJP to check whether the given no. is Sunny no. or not");
							// sunny no.--> the given no.,next no. must be square root.then given no. is sunny no.
							// sunny no.--i think--eg-n=8 then 8+1(default)=9 &then 9 is perfect square of any.then its sunny no.(i.e 8).
			/*				boolean flag=false;
							int n=8;
							int n1=n+1;
							for(int i=1;i<=n;i++) {
								if (i*i==n1) {
									flag=true;
									System.out.println(n+" is a sunny no.");
								}
							}
							if(flag==false) {
								System.out.println(" its not an sunny no.");
							}
															*/

System.out.println("25)********** WAJP to reverse the given numbers");

		/*				int n=12345;
						int d; int rev=0;
						while(n>0)
						{
							d=n%10;
							rev=rev*10 +d;
							n=n/10;
						}
						System.out.println(rev);    */

System.out.println("26)********** WAJP to check whether the given no. is pallindrome or not");

		/*				//pallindrome->reverse also same.
						int n=123321;
						int d;
						int rev=0; int copy=n;
						while(n>0) {
							d=n%10;
							rev=rev*10 +d;
							n=n/10;
						}
						if(copy==rev) {
							System.out.println(copy+" it is a pallindrome no");						
						}
						else
							System.out.println(copy+" its not an pallindrome no.");
															*/
			
System.out.println("27)********** WAJP to swap two numbers by using extra(third) variable");
			
		/* 				int a=10; int b=20;
						int temp=a;
						System.out.println(a+" is the a");
						System.out.println(b+" is the b");
						a=b;
						b=temp;
						System.out.println(a+" is the a");
						System.out.println(b+" is the b");        */
						

System.out.println("28)********** WAJP to swap two numbers without using third variable");

		/*				int a=10; int b=20;
						System.out.println(a+" is the a");
						System.out.println(b+" is the b");
						a=a+b;
						b=a-b;
						
						a=a-b;
						System.out.println(a+" is the a");
						System.out.println(b+" is the b");			*/
			
System.out.println("29)********** WAJP to check whether the given no. first digit is even or odd");

		/*				int a=745515;
						while(a>=10) // 100% correct ,,!=(a>=0) this leads to infinite loop.
						{
						a=a/10;
						}
							if(a%2==0) {
								System.out.println(" the first digit is even");
							}
							else
								System.out.println(" the first digit is odd");
																		*/

System.out.println("30)********** WAJP to check whether the given no. xylem or phloem or not");
					
				// xylem,phloem?????
				//xylem--->eg->1234--1+4=5,2+3=5. 
				//phloem--eg-->12345--1+5=6,2+3+4=9..outer no.==inner no.--> condition false
														//so its not a phloem no.
		/*				int n=1234;
						int innersum=0;
						int l=n%10; //14
						n=n/10;
						while(n>=10) {
							int d=n%10;
							innersum=innersum+d;
							n=n/10;
						}
							int outersum=l+n;
							if(innersum==outersum) {
								System.out.println("it is a xylem no.");
							}
							else {
								System.out.println("it is a phloem no.");
							}
														*/

System.out.println("31)*********** WAJP to print fibonacci series(0-8)");	

		/*					int n=8;
							int a=0; int b=1; int c=0;
				
							for(int i=1;i<=n;i++) {
								System.out.println(a);
								c=a+b;
								a=b;
								b=c;
							}                */

				
	System.out.println("32)********** WAJP to print nth/n fibonacci series");		
					
		/*					int n=8;
							int a=0; int b=1; int c=0;
							int target=7;
							for(int i=1;i<target;i++) {
								c=a+b;
								a=b;
								b=c;
							}
							System.out.println(a);
													*/

System.out.println("33)********* (incomplete) WAJP to check whether the given no. is Automorphic no. or not?");

						// Automorphic no.
		/*					int n=10;
							int sq=n*n;
							int copy=n;
							while(n>0)
							{
								if(n%10==sq%10) {
									n=n/10;
									sq=sq/10;
								}
								else {
									break;
								}
							}
							if(n==0)
							{
								System.out.println(" its a automorphic number");
							}else
								System.out.println(" its not an automorphic number ");
							// output-->its not an automorphic number 
																				*/

System.out.println("34)*********** WAJP to check whether the given no. is Tech no. or not?...not get now");

		// tech no. eg 2025-->20|25
		// 4<--count the digits.   this(count) is even or odd we have to check.
		// we have to divide the given no. into two parts.
		//if we add 2numbers we will get 1number.
		//we should check that number's square is equal to the given no.(2025).
	
		/*				int n=2025; int count=0; int copy=n;
						while(n>0) {
							n=n/10;
							count++;
						}
						// sopln(" no. of digit" + count); cross tha. no need of this.
						if(count%2==0) {
							count=count/2;
							int div=1;
							for(int i=1;i<=count;i++) {
								div=div*10;  // haan .ye he hai.
							}
							int l=copy%div;
							int f=copy/div;
							int sum=l+f;
							if((sum*sum)==copy){
								System.out.println(" it is a tech no.");
							}
							else {
								System.out.println(" its not a tech no.");
							}
						} 
						else 
							System.out.println("its not a tech no.");
																			*/
			
System.out.println("35)********** WAJP to print nth prime number (in b/w the range)?...not get now");	

	/*					int count1=0;
						int target=4;
						for(int i=1;count1<target;i++) {
							int count=0;
							for(int j=1;j<=i;j++) {
								if(i%j==0) {
									count++;
								}
							}
							if(count==2) {
								count1++;
							}
							if(count1==target) {
								System.out.println(i);
							}
						}
			                                        */

System.out.println("36)********** WAJP to check whether the given no. is Happy no. or not");

				//Happy number-->

		/*				int num=13;
						while(true) {
							int sum=0;
							while(num>0) {
								int d=num%10;
								sum=sum+(d*d);
								num=num/10;
							}
							if(sum==1) {
								System.out.println(" it is a happy no.");
								break;
							}
							else if(sum==4) {
								System.out.println(" it is not a happy no.");
								break;
							}
							num=sum;
						}
																*/













	       
	       
}
	}