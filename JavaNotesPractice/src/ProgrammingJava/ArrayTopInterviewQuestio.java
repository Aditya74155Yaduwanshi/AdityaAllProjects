package ProgrammingJava;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayTopInterviewQuestio {
public static void main(String []args)	{
	
System.out.println("1)************* Write a program to reverse the array");	
	
/*	int []a= {1,2,6,3,6,6,3,56,33,22,99};
	for(int i=a.length-1;i>=0;i--) {
		System.out.println(a[i]);
		
	}                                              */
	
System.out.println("2)************* How do you find the missing number in a given integer array of 1 to 10?");	
	
/*			int []a= {1,2,4,5,8,9,10};
			int count =0;
				for(int j=1;j<=10;j++) {
				count=0;           // V.IMP if not this...then count everytime not become 0.
					for(int i=0;i<=a.length-1;i++) {
						if(j==a[i]) {
							count++;
							break;
						}
					}
						if(count==0)	
						System.out.println("missing no. is "+ j);
				}	
				                                            */
//System.out.println("************** How do you find the duplicate number on a given integer array?");				
//				
//				int[] a= {1,3,5,7,9,3,5,6,0};
//				//System.out.println(a[8]);
//				for(int i=0;i<a.length;i++) {
//					for(int j=1+i;i<=a.length;j++) {
//						
//						if(a[i]==a[j]) {
//							System.out.println("duplicate no. is "+ a[i]);
//						}
//					}
//				}
//				
//				
//				 //Initialize array   
//		        int [] arr = new int [] {1, 2, 3, 4, 2, 7, 8, 8, 3};   
//		          
//		        System.out.println("Duplicate elements in given array: ");  
//		        //Searches for duplicate element  
//		        for(int i = 0; i < arr.length; i++) {  
//		            for(int j = i + 1; j < arr.length; j++) {  
//		                if(arr[i] == arr[j])  
//		                    System.out.println(arr[j]);  
//		            }  
//		        }  
		    
				

System.out.println("3)************* How do you find the duplicate number on a given integer array?");
/*			int[] a= {1,3,5,7,9,3,5,6,0};	
			for(int i=0;i<=a.length-2;i++) {
				for(int j=1+i;j<=a.length-1;j++) {
					if(a[i]==a[j]) {
						System.out.println("duplicate no. is "+ a[j]);
					}					
		        }
			}	                               */
				
System.out.println("4)************* How do you PRINT/find all pairs of an integer array whose sum is equal to a given number?");				
	/*		int []a= {1,2,3,4,5,6,7,8};	
			int number= 5;	
			for(int i=0;i<=a.length-2;i++) {
				for(int j=1+i;j<=a.length-1;j++) {	
				     if(a[i]+a[j]==number)
				    	 System.out.println(" the piar of number is "+a[i] +" "+a[j]);
				
				}
			}                                                       */
		
System.out.println("5)************* How do you find duplicate numbers in an array if it contains multiple duplicates?");	
/*			int []a= {1,2,3,2,3,4,3,46,6,6,34,4,5,6,7,8};	
			int count;	
			for(int i=0;i<=a.length-2;i++) {
				count=1;
				for(int j=1+i;j<=a.length-1;j++) {	
					if(a[i]==a[j]) {
						count++;
						a[j]=-1;
					}
	
				} if(count>1 & a[i]!=-1) {  // or count>=2
					System.out.println("duplicate no. is "+ a[i]);
					//if ask no of times i.e count then
					System.out.println("count of duplicate no. "+ a[i]+ " is " +count);
				}	
	
			}                                                            */
			
//			int []b= {1,2,3,2,3,4,3,46,-1,6,6,34,-1,4,5,6,7,8};
//			// suppose if negative or u assign a[j] value .lets say -1..have in array then
//			//****** before******** any loop write this one loop..
//			//******* GOT THE CONCEPT ********
//			int countcount=0;       int k;
//			for( k=0;k<=b.length-1;k++) {
//								if(b[k]==-1) {
//					System.out.println("duplicate no. is "+b[k]);
//					countcount++;// if ask count also then comment above line.
//					
//				}
//			}	System.out.println("count  is " +countcount);	
//				
			
System.out.println("6)*************  How to remove duplicates from a given array in Java?");			
/*				int []a= {1,2,3,2,3,4,3,46,6,6,34,4,5,6,7,8};	
				int count;	
				for(int i=0;i<=a.length-2;i++) {
					count=1;
					for(int j=1+i;j<=a.length-1;j++) {	
						if(a[i]==a[j]) {
							count++;
							a[j]=-1;
						}

					} if(count>=1 & a[i]!= -1 ) { 
						System.out.println(a[i]);
					}	
			
				}
System.out.println("{{{{{");			
System.out.println("AAAAAAA earlier question mai print only duplicate(i.e.come more than one)");			
System.out.println("AAAAAAA and is question mai says remove duplicate..therefore");			
System.out.println("AAAAAAA dont print only duplicate(i.e.come more than once)");			
System.out.println("                                                            }}}}}");			?*/
			
System.out.println("7)************* How to convert a byte array to String?");			
/*				byte [] a= {'1','2','3'};
				byte [] b= { 1, 2, 3};    //*** NO OUTPUT *** I.E.
				byte [] c= {'a','b','c'};
			//	byte [] e= {A,B,C}; OR {a,b,c}; //cannot convert byte array to byte..<-OUTPUT
				
			    String str1 = new String(a);
			    String str2 = new String(b);
			    String str3 = new String(c);
			    
			System.out.println(str1);
			System.out.println(str2);
			System.out.println(str3);
			                                             */
			
			
System.out.println("8)************* How to check if array contains a number in Java?");			
/*			char[]a= {'a','s','d','f','2','4','s','a','A','D','D'};
			for(int i=0;i<=a.length-1;i++) {
				if(a[i]>=48 & a[i]<=57) {
					System.out.println("array contains a no. that is "+ a[i]);
					
				}
			}                                                 */
			
System.out.println(" not done      |||>>>>>>>  BY SEQUENTIAL SEARCH");			                                              
System.out.println(" not done      |||>>>>>>>  BY BINARY SEARCH");				                                              
			                                              
System.out.println();
System.out.println("9)************* Write a program to find intersection & union of two sorted arrays in Java?");
// eg-input are {21, 34, 41, 22, 35} and {61, 34, 45, 21, 11} o/p=={34,21}");
// i.e.present in both array that value.

/*          UNION  &  INTERSECTION
  
  	The union and intersection of two sorted arrays are
	fundamental operations in computer science and data analysis. 
	In Java, these operations can be performed efficiently on two sorted arrays
	by utilizing their inherent order. The union of two arrays is the set of all
	elements that are in either array(((means unique once i.e.one time come{{ doesnt mean
    remove duplicate one time also see example}})), while the intersection is the set of all
	elements that are common to both arrays. These operations are commonly
	used in a wide range of applications, including database management, 
	information retrieval, and statistics
                                                                     */
/*	Eg--                                              Example 2:
        Input:                                        Input
		arr1[] = {2, 5, 6}                            arr1[] = {2, 3, 6, 7, 9}
		arr2[] = {4, 6, 8, 10}                        arr2[] = {1, 3, 5, 6, 8}
	Output:                                           Output:
		Union: {2, 4, 5, 6, 8, 10}                    Union: {1, 2, 3, 5, 6, 7, 8, 9}
		Intersection : {6}                            Intersection : {3, 6}           */

System.out.println("10) @@@@@@@ finding intersection b/m|of two arrays");
	/*			int[]a= {1,2,3,4,8,6};
				int[]b= {9,8,7,6,5,0};
				for(int i=0;i<=a.length-1;i++) {
					for(int j=0;j<=b.length-1;j++) {
						if(a[i]==b[j]) {
							System.out.println("intersection value is "+b[j]);
						}
					}
				}                                    */

System.out.println("OnLy ScEnArIo DONE now   @@@@@@@ finding union b/w|of two arrays ");
	/*			int[]a= {1,2,3,4,8,6}; //if{+++,2},{+++,2,2,2,3}   FAILS
				int[]b= {9,8,7,6,5,0}; //if{+++,9},{+++,9,8,9}     FAILS
				int count; 
				for(int i=0;i<=a.length-1;i++) {
					count=1;
					for(int j=0;j<=b.length-1;j++) {
						if(a[i]==b[j]) {
							count++;
							a[i]=-1;  //**a[i]!=a[j].      	// W  R  O  N  G
						}			                        //    C O N C E P T
					}if(count>0 && a[i]!=-1) {
					System.out.println(a[i]);            //     W H O L E   N O T   W O R K
					}
				}                                        //** TRY EVERYTHING FROM loop & if **
				for(int i=0;i<=b.length-1;i++) {
					System.out.println(b[i]);
				}
				                                                        */

System.out.println("********* NOT DONE together find union & intersection.");
System.out.println();				
			
System.out.println("*****any condition work**** There is an array with every element repeated twice/ANY except one. Find that element?");	
	/*				int[]array= {1,3,5,4,2,4,2,5,5,5,5,23,3,1,-1,-1};
					int count=0;
													
													for(int i=0;i<=array.length-1;i++) {
														if(array[i]==-1) {
															count++;
														}
													}if(count==1)
														System.out.println("not repeated twice// only once come -1");
					
					
					for(int i=0;i<=array.length-2;i++) {
						count=0;
						for(int j=1+i;j<=array.length-1;j++) {
//							if(array[i]!=array[j]) {
//								count--;
//								                       not wala dont work...dont spend time
//							}
//							
//						}if(count==0)
//						System.out.println(" not repeated twice "+array[i]);
					
							if(array[i]==array[j]) {         //if this condition...then only works for twice repeated.
								count++;                     //array[i]=-1;array[j]=-1
								array[j]=-1;                 //}if(array[i] != -1){sysou("only once come"+array[i])}
							}
						}if(count==0 && array[i]!=-1)
						System.out.println("not repeated twice// only once come "+array[i]);
					}                                                             
					                                        */

System.out.println("11)************** How to find common elements in three {sorted} array?");
	/*			int[]arr1= {1,2,3,40,30,20,22};
				int[]arr2= {9,7,8,5,1,30,20,55};
				int[]arr3= {1,3,5,30,12,45,2};
                                                                       //if more than once repeated in all three array.
				for(int i=0;i<=arr1.length-1;i++) {                   // then we use count approach..but it might come..
					for(int j=0;j<=arr2.length-1;j++) {
						for(int k=0;k<=arr3.length-1;k++) {
						//	if(arr1[i]==arr2[j]==arr3[k]) The operator == is undefined for the argument type(s) boolean, int
							if(arr1[i]==arr2[j])
							 {
								if(arr2[j]==arr3[k])
								{
									System.out.println("common elements in three array is "+arr3[k]);
								}
							 }
						}
					}
				}	
				                                                     */
System.out.println("12)************** to find the first repeating element(can be twice/thrice any.. but first) of integers?");
/*					int[]a= {23,45,1,4,22,67,1,44,22,7,9,44,0};
					int count=0;
					for(int i=0;i<=a.length-2;i++) {
						count=0;
						for(int j=1+i;j<=a.length-1;j++) {
							if(a[i]==a[j]){
								count=1;
								System.out.println("first repeating element is "+a[j]);   // a[i] both same here,because both equal acc. to condition.
								//break; because second break but 1st loop run. i.e.output 1,22,44 come.
							}
						}if(count==1)
						break;  // now correct if 1st loop break..therefore 2nd also break.
					}                                                                    
					                      */

System.out.println("13)******imp***** How to find first non-repeating element in array of integers?");
/*					int[]a= {44,1,4,22,67,1,4,44,22,7,9,44,0};
					int count=0;
					for(int i=0;i<=a.length-2;i++) {
						count=0;
						for(int j=1+i;j<=a.length-1;j++) {
						//	if(a[i]!=a[j]){   		*** NOT WALA DONT WORK ***
							if(a[i]==a[j]) {
								count=1;
							
							}
						}if(count==0) {
							System.out.println("first non repeating element is "+a[i]);
							break;
						}
						 
					}                                        */
System.out.println("14)************** Given an array of of size n and a number k, find all elements that appear more than n/k times?");  
//For example, if the input arrays is {3, 1, 2, 2, 1, 2, 3, 3} and k is 4, 
//     then the output should be [2, 3]. Note that size of array is 8 (or n = 8),
//     so we need to find all elements that appear more than 2 (or 8/4) times.
//     There are two elements that appear more than two times, 2 and 3.

	/*				int []a= {3,1,2,2,1,2,3,3};
					int k =4;    //given
					int n=a.length;  //System.out.println(n);
					int repeat=n/k;	 // System.out.println(repeat); i.e=2
					int count=0;
					
					for(int i=0;i<=a.length-1;i++) {
						count=1;
						
//	for(int j=0;j<=a.length-1;j++) {						
//	if(a[i]==a[j]) {                    got it why it dont print anything
//	count++;                        because a[i] becaomes -1 when a[j] runs 2nd time.
//	a[j]=-1;
//		}
							
						for(int j=1+i;j<=a.length-1;j++) {
								
							if(a[i]==a[j]) {
								count++;
								a[j]=-1;
							}
						}if(count>repeat && a[i]!=-1)
							System.out.println("element more than n/k appear is "+a[i]);
					}                                    */

System.out.println("15)************** Write a program to find the sum of elements in an array");
/*					int arr[]= {2,5,8,4,3,6,2,4,4,12};
					int sum=0;
					for(int i=0;i<1;i++) {
						for(int j=1+i;j<=arr.length-1;j++) {  //j=1 this condition it works.
					//		sum=arr[i]+arr[j];  output =14  because add 1st & last one element.
					
					//	sum=sum+ arr[i]+arr[j]; also wrong outout =66...because everytime add 1st element.
							
							sum=sum+arr[j];
						}sum=arr[i]+sum;
						 System.out.println("sum of array is "+sum);
					}                                                         
                                            */
//     O  R

//					int arr[]= {2,5,8,4,3,6,2,4,4,12};
//					int sum=arr[0];                     GOT WHY NOT COUNTING LAST ...
//					for(int i=1;i<arr.length-1;i++) {		  AFTER DEBUGGING ALSO DIDNT GET WHY					
//						sum=sum+arr[i];                     NOT TAKING LAST ELEMENT..
//					} System.out.println("sum of array is "+sum);    by observing line by line gotIT...

	/*				int arr[]= {2,5,8,4,3,6,2,4,4,12};
					int sum=arr[0];                                 // cORRECTED MISTAKE
					for(int i=1;i<=arr.length-1;i++) {	
						sum=sum+arr[i]; 
					} System.out.println("sum of array is "+sum);           */
//     O R

	/*				int arr[]= {2,5,8,4,3,6,2,4,4,12};
					int sum=0;                                 // cORRECTED MISTAKE
					for(int i=0;i<=arr.length-1;i++) {	
						sum=sum+arr[i]; 
					} System.out.println("sum of array is "+sum);           */

System.out.println("16)************** Write a Java program to find triplets in three array whose sum is equal to given number?");
					
	/*				int[]a= {1,3,5,7,9};
					int[]b= {2,4,6,8,0};
					int[]c= {1,2,3,4,5};
					int sum=8;
					for(int i=0;i<=a.length-1;i++) {
						for(int j=0;j<=b.length-1;j++) {
							for(int k=0;k<=c.length-1;k++) {
								if(a[i]+b[j]+c[k]==sum) {
									System.out.println("the triplets are "+a[i]+" "+b[j]+" "+c[k]);
								}
							}
						}
					}                                   */

System.out.println("17)************** Write a Java program which finds triplets in the given array whose sum is equal to given number?");					
	/*			int[]a= {1,2,4,3,6,7,1,5,6,8};
				int sum=8;
				for(int i=0;i<=a.length-1;i++) {
					for(int j=1+i;j<=a.length-1;j++) {
						for(int k=1+j;k<=a.length-1;k++) {
							if(a[i]+a[j]+a[k]==sum) {
								System.out.println("the triplets are "+a[i]+" "+a[j]+" "+a[k]);
							}
						}
					}
				}              	           */
					
System.out.println("18)************* Write a Java program to find array triplets such that sum of first two elements equals the third element?");					
//						int[]a= {1,2,4,3,6,7,1,5,6,8};
//						int sum=8;
//						for(int i=0;i<=a.length-1;i++) {
//		N O T					for(int j=1+i;j<=a.length-1;j++) {
//		 C O R R E C T						for(int k=1+j;k<=a.length-1;k++) {
//			W H A T									if(a[i]+a[j]==a[k]) {
//			   A S K						System.out.println("the triplets are "+a[i]+" "+a[j]+" = "+a[k]);
//									}
//								}
//							}
//						}	
//					
					
		/*				int[]a= {1,2,4,3,6,7,1,5,6,8};
						for(int i=0;i<=a.length-3;i++) {  // !=length-1...i know why.
						
									if(a[i]+a[1+i]==a[2+i]) {
										System.out.println("the triplets are "+a[i]+" "+a[1+i]+" = "+a[2+i]);
									}
								}                    */

System.out.println();						
System.out.println("AAAAAAA   B Y    T A K I N G   L I T T L E   H E L P  AAAAAA ");							
System.out.println();					
					
System.out.println("19)************** Find the minimum and maximum element in an UNSORTED array");					
	/*			int[]a= {6,8,4,8,6,34,55,21,55,2,3,4};	
				int max=a[0];	int min=a[0];   // or I think also by max,min=0..ist same ...like temp=0;
				for(int i=1;i<=a.length-1;i++) {
					if(a[i]>max) {
						max=a[i];
					}
					if(a[i]<min) {
						min=a[i];
					}
				}	
				System.out.println("the maximum element is "+max+ " & minimum is "+min);
											*/
				
				int[]abcd= {6,8,4,8,2,3,4};
				  for (int i = 0; i < abcd.length; i++) {     
			            System.out.println(abcd[i] + " ");    
			        }    

				  for (int i = 0; i < abcd.length; i++) {     
			            System.out.print(abcd[i] + " ");    
			        }  
System.out.println();
System.out.println("20)****IMP******* Write a program to sort the given array ((ascending order))");
	/*			int[]a= {6,8,4,8,6,34,55,21,55,2,3,4};			
				int temp=0;
				// to sort array....from a[i] to everyone a[j].
				for (int i=0;i<=a.length-1;i++) {
					for(int j=1+i;j<=a.length-1;j++) {
						if(a[i]>a[j]){                 //    G O T   I T   L O G I C
							temp=a[i];
							a[i]=a[j];
							a[j]=temp;
						}
					}
				}	
				//to print the sorted array
				for(int i=0;i<=a.length-1;i++) {
					System.out.print(a[i]+" ");
				}                                                */

System.out.println("21)*************** Find the occurrence of an integer in the array");
	/*			int[]a= {6,8,4,8,6,34,55,21,55,6,3,6,3,6,2,3,4};
				int occurence=6;
				int count=0;
				for(int i=0;i<=a.length-1;i++) {
					if(a[i]==occurence){
						count++;
					}
				}
				System.out.println("the integer "+occurence+" occurence is "+count); */


System.out.println("22)*************** Sort the array of 0s, 1s, and 2s also calles �Dutch National Flag problem�");
	// consist of only 0,1,2.
		/*		int []a={0, 1, 1, 0, 1, 2, 1, 2, 0, 0, 0, 1};          //0, 1, 2, 0, 1, 2};
				int temp=0;
				for(int i=0;i<=a.length-1;i++) {
					for(int j=1+i;j<=a.length-1;j++) {
						if(a[i]>a[j]) {
							temp=a[i];
							a[i]=a[j];
							a[j]=temp;
						}                     // I DONE BY NORMAL SORTING ITS AN ASCENDING ORDER..Q asking.
					}
				}	
				for(int i=0;i<=a.length-1;i++) {
					System.out.print(a[i]+" ");
				}	                                    */
System.out.println();
System.out.println("23) also sort by ...Arrays.sort( )...not sopln{{even in normal array not work}} but use loop to print. ");
	/*			int[]a= {23,65,8,7,44,66,23,543,22};
				Arrays.sort(a);
				for(int i=0;i<=a.length-1;i++) {
					System.out.print(a[i]+" ");
				}													*/
System.out.println();
System.err.println();

System.out.println("24)*************** Move all the negative elements to one side of the array");
System.out.println("             its also asking like sort array...like 0&1 wala question");

/*				int []a= {-2,-6,33,44,22,55,-55,-6,-7,33,6,5,3,3,0};
				Arrays.sort(a);  // F O R    S O R T I N G.    or also by SWAP concept.
				System.out.println(Arrays.toString(a));// ITS for array FORMAT representation(( != for SORTING )
   //  O  R   for representation
			  for(int i=0;i<=a.length-1;i++) {
				  System.out.print(a[i]+" ");         // for array repsentation ( != for sorting )
			  }                                  */
			  

System.out.println();
System.out.println("25)************** Find the Kth largest and Kth smallest number in an array");
	/*			int[]a= {1,3,6,4,22,33,-2,-4,55,6,8,9};
				Arrays.sort(a);
				int k=3;     // if largest & smallest therefore by default k=1. 
				
				//for(int i=0;i<=a.length-1;i++) {   no need
				System.out.println(Arrays.toString(a)); // to show sorted array or by loop also
				
					System.out.println("the "+k+" largest is "+ a[a.length-k]);    // because index
					System.out.println("the kth smallest is "+a[k-1]);		    	// start at 0.
				
// suppose if ask 5th largest and 3rd smallest...then int k=5...a[a.length-k] & small=3...a[small-1] ;
                                                      */

System.out.println("26)************** Subarray with given Sum	solve");
	/*			int[]a= {1,2,3,4,3,5,7};
				int sum=15; int total=0;
				for(int i=0;i<=a.length-1;i++) {
					total=0;        // U forgot this Its V. I M P....1st MISTAKE
					for(int j=1+i;j<=a.length-1;j++) {
						total=a[j]+total;
						if(a[i]+total==sum) {
//2nd MISTAKE						System.out.println("from index "+a[i]+" to "+a[j]+" sum is "+sum);
							System.out.println("from index "+i+" to "+j+" sum is "+sum);
						}
					}
				}
// after correcting both mistake ....now answer is correct.                     */
System.out.println("  ||>> very good ADI   ");


System.out.println("27)***INCOMPLETE***** Given an unsorted array of integers, find the length of the longest consecutive elements sequence?");
//Given an array of integers, find the length of the longest sub-sequence 
//such that elements in the subsequence are consecutive integers,
//the consecutive numbers can be in any order. ***any order not normal order***

// if Qask length or element who is consecutive come ....both same approach..just little difference in last.

	/*			int[]a= {4,7,3,5,9,2,33,55,34,78};
				Arrays.sort(a);
// or {to sort} also
//				int temp=0;
//				for(int i=0;i<=a.length-1;i++) {
//					for(int j=1+i;j<=a.length-1;j++) {
//						if(a[i]>a[j]){
//							temp=a[i];
//							a[i]=a[j];
//							a[j]=temp;
//						}
//					}
//				}
//                System.out.println(Arrays.toString(a));  // also by loop to iterate value.

               // System.out.println(Arrays.toString(a));  to check sorted or not
				int temp=0;
				for(int i=0;i<a.length-1;i++) {
					if()
						
					}   INCOMPLETE
					
				}                     */



System.out.println();System.out.println();System.out.println();System.out.println();

System.out.println(" **********************************************************");
System.out.println();
System.out.println("**** Q NOTES  ***");
System.out.println();

System.out.println("1) WAJP to create dynamic array & print the values");
System.out.println(" or  WAJP to take elements from the user by using scanner class");
			/*			Scanner s=new Scanner(System.in);
						System.out.println("enter the Array size");
						int size=s.nextInt();
						int []a =new int[size];
						System.out.println("enter the array elements: ");
						
						for(int i=0;i<size;i++) {
							a[i]=s.nextInt();
						}
						System.out.println("************");
						for(int i=0;i<size;i++) {
							System.out.println(a[i]);
						}                                             */
						
						

System.out.println("2) WAJP even elements from the array");
		/*				Scanner s=new Scanner(System.in);
						System.out.println("enter the Array size");
						int size=s.nextInt();
						int []a =new int[size];
						System.out.println("enter the array elements: ");
						
						for(int i=0;i<size;i++) {
							a[i]=s.nextInt();
						}
						System.out.println("************");
						boolean flag= false;
						for(int i=0;i<size;i++) {
							if(a[i]%2 == 0) {  				// only this condition change.
							flag=true;                        
							System.out.println(a[i]);
							}
						} 
						if (flag == false)    // VERY VERY VERY IMP,dont underrate everything adi.
						{
							System.out.println("there is no any even element present in the array.")
						}                                            */



System.out.println("3) WAJP to print odd index elements");
			/*			Scanner s=new Scanner(System.in);
						System.out.println("enter the Array size");
						int size=s.nextInt();
						int []a =new int[size];
						System.out.println("enter the array elements: ");
						
						for(int i=0;i<size;i++) {
							a[i]=s.nextInt();
						}
						System.out.println("************");
						for(int i=0;i<size;i++) {
							if(a[i]%2 != 0) {						 // only this condition change.
							System.out.println(a[i]);
							}
						}    											*/


System.out.println("4) WAJP to find an average of array");
		/*				int []a= {10,20,30,40,50};
						
						int sum=0;
						for(int j=0;j<a.length;j++) {
							sum=sum+a[j];
						}
						int avg=sum/a.length;
						System.out.println(avg);         */


System.out.println("5) WAJP to find prime number in an array  {{mistake}}");
		/*				int []a= {1,3,5,15,17,18,21,22,47,56};
						for(int j=0;j<a.length;j++) {
							int count=0;
							for(int x=1;x<a[j];x++) {
	DEBUG ADI							if(a[j] % x == 0) {
	DONT KNOW							count++;
	WHERE MISTAKE.							}
							}
						
						if(count == 2) {
							System.out.println(a[j]);
						}
						}                                              */

System.out.println("6) WAJP to copy 1 array elements to another array ");
		/*				Scanner s=new Scanner(System.in);
						System.out.println("enter the Array size");
						int size=s.nextInt();
						int []a =new int[size];
						int []b=new int[a.length];
						System.out.println("enter the array elements: ");
						
						for(int i=0;i<a.length;i++) {
							a[i]=s.nextInt();
						}
						for(int i=0;i<b.length;i++) {
							b[i]=a[i];
						}
						for(int k=0;k<b.length;k++) {
							System.out.println(b[k]);
						}                                        */


System.out.println("7) WAJP to merge two array into one array");
/*	Scanner s=new Scanner(System.in);
	System.out.println("enter the Array size");
	int size=s.nextInt();
	int []a =new int[size];
	System.out.println("enter the array elements: ");
	
	for(int i=0;i<a.length;i++) {
		a[i]=s.nextInt();
	}
	
	System.out.println("enter the 2nd Array size");
	int size1=s.nextInt();
	int []b =new int[size1];
	System.out.println("enter the 2nd array elements: ");
	
	for(int i=0;i<b.length;i++) {
		b[i]=s.nextInt();
	}

								int []c= new int[a.length+b.length];
								int temp=0; int temp1=0;
								for(int i=0;i<c.length;i++) {
									if(temp<a.length) {
										c[i]=a[temp++];
									}
									else {
										c[i]=b[temp1++];
									}
								}
								for(int i=0;i<c.length;i++) {
									System.out.println(c[i]);
								}                                   */
								
System.out.println("8) WAJP to merge two array (in single array) in zigzag manner ");
		/*						int []a= {1,3,5,7,9};
								int[]b= {2,4,6,8};
								
								int c[]= new int[a.length+b.length];
								int temp=0; int temp1=0;
								
							//	for(int i=0;i<a.length;)   u done wrong
								for(int i=0;i<c.length;)	//******************************************************************************************************************
								     // DONT increment here.....100% syntax correct
									{
									if(temp < a.length) {
										c[i] = a[temp++];
										i++;}
									
									if(temp1 < b.length) {
										c[i] = b[temp1++];
										i++;}
								}
								for(int i=0;i<c.length;i++) {
									System.out.println(c[i]);
								}
								                                     */

System.out.println("9) WAJP to reverse the given array");
	/*				int []a= {1,2,3,4,5,6};
					int []b= new int[a.length];
					//int temp++;
					int temp=0;
					
					for(int i=a.length-1;i>=0;i--) {
						b[temp++]=a[i];
					}
					for(int i=0;i<b.length;i++) {
						System.out.println(b[i]);
					}                                    */

System.out.println("10) WAJP to check whether the given array is pallindrome or not---2 logic");
	/*				int []a= {1,2,3,444,3,2,1};
					int[]b= new int[a.length];
					int temp=0;
					for(int i=a.length-1;i>=0;i--) {
						b[temp++]=a[i];
					}												// 1st logic
					boolean flag= false;
					for(int i=0;i<a.length;i++) {
						if(a[i]==b[i]){
							flag=true;
						}
						else {
							flag=false;
							break;
						}
					}if(flag==true) {
						System.out.println("this is pallindrome array");
					}
					else {
						System.out.println("this is not a pallindrome array");
					}																
																
																*/
	/*				int []a= {1,2,3,444,3,2,1};	
					boolean flag=false;
					int temp=0; int temp1=a.length-1;
					while(temp<temp1) {
						if(a[temp] == a[temp1]){
							flag=true;
							temp++;
							temp1--; // not temp1++       2nd logic
						}
						else {
							flag=false;
							break;
						}
					}
						if(flag==true) {
							System.out.println("this array is pallindrome");
						}
						else {
							System.out.println("this array is not pallindrome");
						}
															*/

System.out.println("11)**** WAJP to search an element in an array by using linear search technique");
		/*				int []a= {1,5,2,7,3};
						boolean flag=false;;
						int target =2;
						for(int i=0;i<a.length;i++) {
							
								if(a[i] == target) {
									flag=true;
									System.out.println(" the given target is present");
									break;
								}
								//else             not here.
							}
							if(flag==false) {
								System.out.println("the given target is not present");
							}
												*/
																				

System.out.println("12) WAJP to insert an element based on index value into array");
		/*				int []a= {1,2,3,4,5,6};
						int InsertElement=999;
						int index=2;
						int []b=new int[a.length-1];
						int temp=0;
						for(int i=0;i<b.length;i++) {
							if(i == index) {
								b[i]=InsertElement;
							}
							else {
								b[i] = a[temp++];
							}
						}		
						for(int i=0;i<b.length;i++) {
							System.out.println(b[i]);
						}
															*/
						

System.out.println("13) WAJP to remove the elements based on index value into the array");
		/*
						int []a= {1,2,3,4,5,6};
						int index=2;
						int []b=new int[a.length-1];
						int temp=0;
						for(int i=0;i<a.length;i++) {    // not b.length
							if(i != index) {
								b[temp++]=a[i];
								}
						}
						for(int i=0;i<b.length;i++) {
							System.out.println(b[i]);
						}
																	*/


System.out.println("14) WAJP to find maximum elements in an array");

		/*				int[]a= {2,33,44,66,66,8,44,4};
						int max = a[0];
						for(int i=1;i<a.length;i++) {				// Adi MILLIONAIRE.
							if(a[i]>max)
								max=a[i];
						}
						System.out.println(max);
																*/
						
						
System.out.println("15) WAJP to find minimum elements in an array");
						
		/*				int[]a= {29,33,44,66,3,66,8,44,4};
						int min = a[0];
						for(int i=1;i<a.length;i++) {				
							if(a[i]<min)
								min=a[i];
						}
						System.out.println(min);
																*/


System.out.println("16)**** WAJP to sort array elements in ascending order by using bubble sort technique");
						
		/*				int[]a= {29,33,44,66,3,66,8,44,4};
						for(int i=0;i<a.length;i++) {         // very imp line for this .
							for(int j=0;j<a.length-1;j++) {
								if(a[j]>a[j+1]) {
									int temp=a[j];
									a[j]=a[j+1];
									a[j+1]=temp;
								}
							}
						}
						for(int i=0;i<a.length;i++) {
							System.out.println(a[i]);
						}
						
																	*/


System.out.println("17th)**** WAJP to sort array elements in descending order by using bubble sort technique");


			/*			int[]a= {29,33,44,66,3,66,8,44,4};
						for(int i=0;i<a.length;i++) {        
							for(int j=0;j<a.length-1;j++) {
								if(a[j]<a[j+1]) {                       only this line change
									int temp=a[j];
									a[j]=a[j+1];
									a[j+1]=temp;
								}
							}
						}
						for(int i=0;i<a.length;i++) {
							System.out.println(a[i]);
						}											*/

System.out.println("     3 condition for---1st distinct,2nd duplicate elements, 3rd remove duplicate");
System.out.println("18) WAJP to print distinct elements in an array--1st condition");

		/*				int[]a= {29,33,44,66,3,66,8,44,4};
						for(int i=0;i<a.length;i++) {
							int count=0;
							for(int j=i+1;j<a.length;j++) {
								if(a[i] == a[j]) {
									count++;
									a[j]= -1;
								}
							}if(count==0 && a[i] != -1) {
								System.out.println(a[i]);
							}
						}
																			*/

System.out.println("19) WAJP to printing the duplicates from array---2nd codition");
						
			/*					int[]a= {29,33,44,66,3,33,33,66,8,44,4};
								for(int i=0;i<a.length;i++) {
									int count=0;
									for(int j=i+1;j<a.length;j++) {
										if(a[i] == a[j]) {
											count++;
											a[j]= -1;
										}
									}if(count>0 && a[i] != -1) {            //only change
										System.out.println(a[i]);
									}
								}									*/
						
						
System.out.println("20) WAJP to remove the duplicates---3rd condition");

			/*					int[]a= {29,33,44,66,3,44,44,66,8,44,4};
								for(int i=0;i<a.length;i++) {
									int count=0;
									for(int j=i+1;j<a.length;j++) {
										if(a[i] == a[j]) {
											count++;
											a[j]= -1;
										}
									}if(count>=0 && a[i] != -1) {			// only change
										System.out.println(a[i]);
									}
								}											*/

System.out.println("21) WAJP to find 2nd max elements in an array");
		
		/*				int[]a= {29,33,44,66,3,44,44,66,8,44,4};
						int min=a[0];
						for(int i=0;i<a.length;i++) {
							if(a[i]<min) {
								min=a[i];
							}
								
							}
							int max=min;
							int Secmax=0;
							for(int i=0;i<a.length;i++) {
								if(a[i]>max) {
									Secmax=max;
									max=a[i];
								}
									else if(a[i]>Secmax && a[i] !=max) {
										Secmax=a[i];
										
									}
								}
								System.out.println("the first maximum = "+ max);
								System.out.println("the second maximum = "+Secmax);
							
						
																				*/
					
System.out.println("22) WAJP to find 2nd min value/elements from array");


			/*				int[]a= {29,33,44,66,3,44,44,66,8,44,4};
							int max=a[0];
							for(int i=0;i<a.length;i++) {
								if(a[i]>max) {
									max=a[i];
								}
									
								}
								int min=max;
								int Secmin=0;
								for(int i=0;i<a.length;i++) {
									if(a[i]<min) {
										Secmin=min;
										min=a[i];
									}
										else if(a[i]<Secmin && a[i] !=min) {
											Secmin=a[i];
											
										}
									}
									System.out.println("the first minimum = "+ min);
									System.out.println("the second minimum = "+Secmin);
																	*/
								
System.out.println("23)********** WAJP to search an elements in an array by using binary search technique");

		/*					int[]a= {29,33,44,66,3,44,44,66,8,44,4};
							int search =82;
							Arrays.sort(a);
							int l=0; int h=a.length-1; int mid=0;
							boolean flag=false;
							while(l<h)
							{
								mid=(l+h)/2;
								if(a[mid]==search) {
									flag=true;
									System.out.println("the target/search element is found ");
									break;
								}
								else if(search<a[mid])
								{
									h=mid-1;
								}
								else if(search>a[mid])
								{
									l=mid+1;
									
								}
							}
							if(flag==false) {
								System.out.println(" the given element is not present");
							}ap
																*/
							





}	
}
