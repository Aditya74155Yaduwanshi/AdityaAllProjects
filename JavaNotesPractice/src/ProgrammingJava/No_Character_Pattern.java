package ProgrammingJava;

public class No_Character_Pattern {
	public static void main(String[] args) {
		
System.out.println("************** N U M B E R    P A T T E R N ***************");
		System.out.println();System.out.println();System.out.println();
		
System.out.println(" NUMBER PATTERN --- 1  ");
 					int n=5;
 					for(int i=1;i<=n;i++) {
 						for(int j=1;j<=n;j++) {
 							System.out.print(i+" ");
 						}
 						System.out.println();
 					}
		
 System.out.println();System.out.println();System.out.println();
 System.out.println(" NUMBER PATTERN --- 2  ");
 
					    int n1=5;
						for(int i=1;i<=n1;i++) {
							for(int j=1;j<=n1;j++) {
								System.out.print(j+" ");
							}
							System.out.println();
						}
 
						
System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 3  ");
						 
					    int n2=5;
					    int num=1;
						for(int i=1;i<=n2;i++) {
							for(int j=1;j<=n2;j++) {
//														if(num<=25) {
//															System.out.print(num++ +" ");
//														}
//														else {
									System.out.print(num+++" ");
//														}
							}
							System.out.println();
						}
					 
 
System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 4 (( SPACE PYRAMID ))  ");
 
 							int n3=5;
 							for(int i=1;i<=n;i++) {
 								int sum=n3+1;
 								for(int j=1;j<=n3*2-1;j++) {
 									if(i+j>=n3+1 && j-i<=n3-1 && i+j==sum) {
 										System.out.print("* ");
 										sum=sum+2;
 									}
 									else {
 										System.out.print("  ");
 									}
 								}System.out.println();
 							}
 							 
 System.out.println();System.out.println();System.out.println();
 System.out.println(" NUMBER PATTERN --- 5  ");
							 							  
							    int n4=5;
								for(int i=1;i<=n4;i++) {
									for(int j=1;j<=n4;j++) {
										if(i==j) {
											System.out.print(i+" ");											
										}
										else {
											System.out.print("  ");
										}
									}System.out.println();
								}	
 
System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 6  "); 
 
								int n5=5;
								for(int i=1;i<=n5;i++) {
									for(int j=1;j<=n5;j++) {
										if(i%2==0) {
											System.out.print("0 ");											
										}
										else {
											System.out.print("1 ");
										}
									}System.out.println();
								}	
 
System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 7  "); 
 
								int n7=5;
								for(int i=1;i<=n7;i++) {
									for(int j=1;j<=n7;j++) {
										if(j%2==0) {
											System.out.print("0 ");											
										}
										else {
											System.out.print("1 ");
										}
									}System.out.println();
								}	
 

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 8  "); 
 
								int n8=5;
								for(int i=1;i<=n8;i++) {
									for(int j=1;j<=n8;j++) {
										if(i>=j) {
											System.out.print(i+" ");											
										}
										else {
											System.out.print("  ");
										}
									}System.out.println();
								}	 

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 9  "); 
 
								int n9=5;
								for(int i=1;i<=n9;i++) {
									for(int j=1;j<=n9;j++) {
										if(i>=j) {
											System.out.print(j+" ");											
										}
										else {
											System.out.print("  ");
										}
									}System.out.println();
								}	  
 

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 10  "); 
 
								int n10=5;
								int num10=1;
								for(int i=1;i<=n10;i++) {
									for(int j=1;j<=n10;j++) {
										if(i>=j) {
											System.out.print(" "+num10++);											
										}
										else {
											System.out.print("  ");
										}
									}System.out.println();
								}	 
 
 

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 11  "); 
 								
								int n11=5;
								for(int i=1;i<=n11;i++) {
									for(int j=1;j<=n11;j++) {
										if(i==1 || j==1 ||i==n || j==n) {
											System.out.print(i+" ");
										}
										else {
											System.out.print("  ");
										}
									}System.out.println();
								}

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 12 wrong want increment in column "); 
 
int n12=5;
int num12=1;
for(int i=1;i<=n12;i++) {
	
	for(int j=1;j<=n12;j++) {
			System.out.print(num12+++" ");
	}
	System.out.println();
}

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 13  "); 
 
								int n13=5;
								for(int i=1;i<=n13;i++) {
									for(int j=1;j<=n13;j++) {
										if(i>=j) {
											if(j%2==0) {										
											System.out.print("0 ");											
										}
										else if(j%2==1) {
											System.out.print("1 ");
										}
										else {
											System.out.print("  ");
										}
									}
									}System.out.println();
								}	 
 	

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 14  ");
						
							int n14=5;
							for(int i=n14;i>=1;i--) {
								for(int j=1;j<=n14;j++) {
									if(i>=j) {
										if(i>=j) {										
										System.out.print(i+" ");											
									}
									else {
										System.out.print("  ");
									}
								}
								}System.out.println();
							}	 

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 15  ");
							
							int n15=5;
							for(int i=n15;i>=1;i--) {
								for(int j=1;j<=n15;j++) {
										if(i+j>=n15+1) {										
										System.out.print(i+" ");											
									}
									else {
										System.out.print("  ");
									}
								
								}System.out.println();
							}

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 16  ");

							int n16=5;
							for(int i=n16;i>=1;i--) {
								for(int j=1;j<=n16;j++) {
									
										if(i<=j) {										
										System.out.print(i+" ");											
									}
									else {
										System.out.print("  ");
									}
								
								}System.out.println();
							}

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 17  ");


System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 18  ");


System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 19  ");


System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 20---DOUBLE PATTERN1  ");

						     	int n20=5;
								for(int i=1;i<=n20;i++) {
									for(int j=1;j<=n20*2-1;j++) {
										if(i+j>=n20+1 && j-i<=n20-1) {
											System.out.print(i+" ");
										}
										else {
											System.out.print("  ");
										}
									}System.out.println();
								}


System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 21  ");


System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 22  ");
						
						    int n22=5;
							for(int i=1;i<=n22;i++) {
								int num22=1;
								for(int j=1;j<=n22*2-1;j++) {
									if(i+j>=n22+1 && j-i<=n22-1) {
										System.out.print(num22++ +" ");
									}
									else {
										System.out.print("  ");
									}
								}System.out.println();
							}
	 

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 23  ");
 
							int n23=5;
							int num23=1;  //yes here
							for(int i=1;i<=n23;i++) {
								int sum23=n23+1;
								for(int j=1;j<=n23*2-1;j++) {
									if(i+j>=n23+1 && j-i<=n23-1 && i+j==sum23) {
										System.out.print(num23+++" ");
										sum23=sum23+2;
									}
									else {
										System.out.print("  ");
									}
								}System.out.println();
							}
	 

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 24 ");

						     	int n24=5;
								for(int i=1;i<=n24;i++) {
									for(int j=1;j<=n24*2-1;j++) {
										if(i+j>=n24+1 && j-i<=n24-1) {
											if(j%2==0) {										
												System.out.print("1 ");											
											}
											else {
												System.out.print("0 ");
											}
										}
											else {
												System.out.print("  ");
											}
										
										}System.out.println();
									}	 
	 	
System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 25");
							
							int n25=5;
							for(int i=1;i<=n25;i++) {
								int num25=1;
								for(int j=1;j<=n25*2-1;j++) {
									if(i+j>=n25+1 && j-i<=n25-1) {
										if(j<5) {										
											System.out.print(num25+++" ");											
										}
										else {
											System.out.print(num25--+" ");
										}
									}else {
									System.out.print("  ");
									}
								}
									System.out.println();
								}	



System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 26 ");
								
								int n26=5;
								int num26=1;
								for(int i=1;i<=n26;i++) {
									
									for(int j=1;j<=n26*2-1;j++) {
										if(i+j>=n26+1 && j-i<=n26-1) {
											if(j<n26) {										
												System.out.print(num26--+" ");											
											}
											else {
												System.out.print(num26+++" ");
											}
										}
										else {
											System.out.print("  ");
										}
									}
										System.out.println();
									}	

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 27 ");

							int n27=5;
							for(int i=1;i<=n27*2-1;i++) {
								int num27=1;
								for(int j=1;j<=n27;j++) {
								//	if(i+j>=n27+1 && j-i<=n27-1) {  
									if(i+j>=n27+1 && i-j<=n27-1) {
										System.out.print(num27+++" ");
									}
									else {
										System.out.print("  ");
									}
								}System.out.println();
							}
							
System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 28 ");

								int n28=5;
								for(int i=1;i<=n28*2-1;i++) {
									for(int j=1;j<=n28;j++) {
										if(i>=j && i+j<=n28*2) {
											System.out.print(i+" ");
										}
										else {
											System.out.print("  ");
										}
									}System.out.println();
								}

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 29 ");

								int n29=5;
								for(int i=1;i<=n29*2-1;i++) {
									int num29=1;
									for(int j=1;j<=n29*2-1;j++) { 
										if(i+j>=n29+1 && i-j<=n29-1
												&& j-i<=n29-1 && i+j<=n29*3-1) {
											System.out.print(num29+++" ");
										}
										else {
											System.out.print("  ");
										}
									}System.out.println();
								}
System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 29.2");

								
								for(int i=1;i<=n29*2-1;i++) {
									int num29=1;
									for(int j=1;j<=n29*2-1;j++) { 
										if(i+j>=n29+1 && i-j<=n29-1
												&& j-i<=n29-1 && i+j<=n29*3-1) {
											System.out.print(num29+" ");
											  if(j<n) {
												  num29++;
											  }else {
												  num29--;
											  }
										}
										else {
											System.out.print("  ");
										}
									}System.out.println();
								}								
								

System.out.println();System.out.println();System.out.println();
System.out.println(" NUMBER PATTERN --- 30 ");

							int n30=5;
							for(int i=1;i<=n30;i++) {
								int num30=i;
								for(int j=1;j<=n30;j++) {
									System.out.print(num30+" ");
									num30=num30+n30;
								}
								System.out.println();
							}
 
 
 
 
 
System.out.println();System.out.println();System.out.println();		
System.out.println("************** C H A R A C T E R    P A T T E R N ***************");		
		
System.out.println();System.out.println();System.out.println();
System.out.println(" CHARACTER PATTERN --- 1 ");

						int nn1=5;
						char ch1='A';
						for(int i=1;i<=nn1;i++) {
							for(int j=1;j<=nn1;j++) {
								System.out.print(ch1+" ");
							}
							System.out.println();
							ch1++;
						}

System.out.println();System.out.println();System.out.println();
System.out.println(" CHARACTER PATTERN --- 2 ");


						int nn2=5;
						//char ch2='A'; not here
						for(int i=1;i<=nn1;i++) {
							char ch2='A';
							for(int j=1;j<=nn2;j++) {
								System.out.print(ch2+++" ");
							}
							System.out.println();
						}

System.out.println();System.out.println();System.out.println();
System.out.println(" CHARACTER PATTERN --- 3 ");

						int nn3=5;
						char ch3='A';
						for(int i=1;i<=nn3;i++) {
							for(int j=1;j<=nn3;j++) {
								System.out.print(ch3+++" ");
							}
							System.out.println();
						}

System.out.println();System.out.println();System.out.println();
System.out.println(" CHARACTER PATTERN --- 4   wrong  ");
//					int nn3=5;
//					char ch3='A';
					for(int i=1;i<=nn3;i++) {
						char ch5=ch3;
						int a=ch3;
						for(int j=1;j<=nn3;j++) {
							System.out.print(ch5+" ");
							a=a+nn3;
							ch5=(char)a;
						}
						System.out.println();
						ch5++;
					}
											

System.out.println();System.out.println();System.out.println();
System.out.println(" CHARACTER PATTERN --- 5");
 
						int nn4=5;
						//char ch4='A';  not here
						for(int i=1;i<=nn4;i++) {
							char ch4='A'; 
							for(int j=1;j<=nn4;j++) {
								if(i%2==0) {
									System.out.print(j+" ");
								}
								else {
								System.out.print(ch4+++" ");
								}
							}
							System.out.println();
							//ch1++;  not required 
						}

System.out.println();System.out.println();System.out.println();
System.out.println(" CHARACTER PATTERN --- 6 ");

						int nn6=5;
						for(int i=1;i<=nn6;i++) {
							char ch6='A';
							for(int j=1;j<=nn6;j++) {
								if(i+j>=nn6+1) {
									System.out.print(ch6+" ");
									ch6++;
								}
								else {
									System.out.print("  ");
								}
							}
							System.out.println();
						}

						
						
System.out.println();System.out.println();System.out.println();
System.out.println(" CHARACTER PATTERN --- 62 ");

						int nn62=5;
						for(int i=1;i<=nn62;i++) {
							char ch62='A';
							for(int j=1;j<=nn62;j++) {
								if(i<=j) {
									System.out.print(ch62+" ");
									ch62++;
								}
								else {
									System.out.print("  ");
								}
							}
							System.out.println();
						}						


System.out.println();System.out.println();System.out.println();
System.out.println(" CHARACTER PATTERN --- 7 ");

int nn7=5;
for(int i=1;i<=nn7;i++) {
	char ch7='A';
	for(int j=1;j<=nn7;j++) {
		if(i>=j) {
			System.out.print(ch7+++" ");
			//ch6++; why, no need
		}
		else {
			System.out.print("  ");
		}
	}
	System.out.println();
}



System.out.println();System.out.println();System.out.println();
System.out.println(" CHARACTER PATTERN --- 8 ");

int nn8=5;
char ch8='A'; // correct
for(int i=1;i<=nn8;i++) {
	for(int j=1;j<=nn8;j++) {
		if(i+j<=nn8+1) {
			System.out.print(ch8+" ");
	
		}
		else {
			System.out.print("  ");
		}
	}
	ch8++;
	System.out.println();
}





	}

}
