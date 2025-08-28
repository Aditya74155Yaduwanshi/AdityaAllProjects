package ProgrammingJava;


import java.lang.reflect.Array;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import java.util.Date;
import java.util.Scanner;

public class StringTopInterviewQuestio {
	public static void main(String []args) throws ParseException {
		
System.out.println("1)*************** reverse a string********");		
		String str = "AdityaYaduwanshi";
		System.out.println(str);
		String rev ="";							
																
//		for (int i = 0; i <= str.length()-1; i++) {
//		     rev =   str.charAt(i) + rev; 
//		}
//		System.out.println(rev);                    
		
		
		
		char []a =str.toCharArray();
		for(int i=0;i<=a.length-1;i++) {
			rev=a[i]+rev;
		}
		System.out.print(rev);

												/*	String str="Aditya yadu";
													String rev="";
													for(int i=str.length()-1;i>=0;i--) {
														// rev=str.charAt(i)+rev; normal string
														 rev=rev+str.charAt(i);
													}
													System.out.println(rev);       */
		
System.out.println("2)************ to find/print duplicate characters in a given string? ");		
		
	 /*	String str = "Ban0000an a a aabasic11122215Adi";
		int count;
		char [] newstring=str.toCharArray();
		for(int i=0;i<=newstring.length-1;i++) {
			count=0;
			for(int j=i+1;j<=newstring.length-1;j++) {
				if(newstring[i]==newstring[j]) {
					count++;
					newstring[j]=' ';
				
				}
			}if(count>0 & newstring[i]!=' ')
			{
				System.out.println(str.charAt(i));
			}
		}                                `						*/
											
													
		
System.out.println("3)************ to count the occurrence of a given character in a string?");		
		
	/*	String str="AdityaaaaaAdiankit"; //"Adityaa aaa  Adian kit" answer same
		int count=0;
		
		char [] charString=str.toCharArray();
		for(int i=0;i<=charString.length-2;i++) {
			count=1;
			for(int j=i+1;j<=charString.length-1;j++) {
				if(charString[i]==charString[j]) {
					count++;
					charString[j]=' ';
				}
			}if(count>1 & charString[i]!=' ') {
				System.out.println("character "+charString[i]+ " occurence is "+count);
			}
		}																						*/
		
System.out.println("4)************ to check if a given string is a palindrome?");		
		
		/*	String str="abbbbbbbbca";
			String rev="";
			for(int i=str.length()-1;i>=0;i--) {
				rev=rev+str.charAt(i);
			}
		    if(str.equals(rev)) { //(str==rev)..always false..because not implement..== for number not for string,have its own method.
		    	System.out.println(str +" is a pallindrome String");
		    }
		
		    else {
		    	System.out.println(str +" is not a pallindrone String");
		    }																*/
		
System.out.println("5)************ to (// != remove) find the duplicate WORD from the String?");
		    
		/*	String str="to remove the duplicate character from the from the String";
		    String [] newString= str.split(" ");
		    int count;    // String nn="";
		    for(int i=0;i<=newString.length-2;i++) {
		    	count=1;
		    	for(int j=i+1;j<=newString.length-1;j++) {
		    		if(newString[i].equals(newString[j])) {//WRONG if( == )..not works for String..for int and char works.
		    			
		    			newString[j]=" ";
		    			count++;
		    		}
		    	}
		    	if(count>1 & newString[i]!=" ") {
		    		System.out.println(newString[i]);
		    		//System.out.println(nn);
		    	   // nn = str.replaceAll(newString[i], "");
		    	}
		    }//System.out.println(nn);	                                  */																	
		    
System.out.println("6)************ to reverse the words in the String");
	/*	    String str=" my fame is my game";
		    String[] newString=str.split(" ");
		    String rev="";
		    for(int i=newString.length-1;i>=0;i--) {
		    //	rev=  newString[i]+rev; prints same acc.to ur loop
		    	rev=  rev +" "+newString[i];
		    }
		    System.out.println(rev);            */
		    
		    
System.out.println("7)*********** to print duplicate character from String ");
		/*	String str="abcdacbdefghaabbbd";
			int count;
			char [] newstr=str.toCharArray();
			for(int i=0;i<=newstr.length-2;i++) {
				count=1;
				for(int j=i+1;j<=newstr.length-1;j++) {
					if(newstr[i]==newstr[j]) {
						count++;
						newstr[j]=' ';
					}
						
				}if(count>1 & newstr[i]!=' ') {
					System.out.println(newstr[i]);
				}
			}                                            */


//System.out.println("****half******* SAME HAI...to find maximum occuring character in a String");
      //      String str= "accdacbd1231123hdv867";


System.out.println("8)************ to  remove a given character from String? ");
        /*     String s="abcdabcdacbdaa";
            // char character='a';
            // 	String nn=  s.replace('a'or character,' ');   for char to char.. replace()
             String nn =s.replaceAll("a","");  // for string to string...replaceAll();
             System.out.println(nn);
             System.out.println(s);          */


System.out.println("9)************ to  remove a given WORD from String? ");
                 
		/*	String s="adi work hard in order to end work hard be hard";
			String remove=" hard";
			String nn =s.replaceAll(remove ,"");  
			System.out.println(nn);
			System.out.println(s);           */


System.out.println("10)************** to print first non repeated (i.e.UNIQUE) character from String?");
		/*	String str= "accdacbd1231123hdv867";
			char [] newstr =str.toCharArray();
			int count;                                        *******imp concept used in thar array question also..
			for(int i=0;i<=newstr.length-2;i++) {
				count=1;
				for(int j=i+1;j<=newstr.length-1;j++) {
					if(newstr[i] == newstr[j]) {
						count++;
						newstr[j]=' ';
					}
				}if(count==1 & newstr[i]!=' ') {
					System.out.println("1st non repeated character is "+str.charAt(i));
				    break;
				}
			}                                                  */


System.out.println("11)************  to count the number of words in a String");

/* 		    String str00= "adi u have to own SEVERAL studynow";
 			String str11= " adi u have to own SEVERAL studynow        ";
 			String str22= " adi u have to own SEVERAL studynow                  ";
 			String str33= " adi  u have to own           SEVERAL            studynow";
 			// same--> String str33= " adi   u have to own           SEVERAL            studynow            ";
 			
 			
 			 String[] str0= str00.split(" ");  //String[] str2= str.split(str); output is -1..& we want to split 
 		//   dont need this to count only	   for(int i=0;i<=str2.length-1;i++)             by spaces..by default store in String[]. 
 			 System.out.println(str0.length+" only this one correct");	 //not str2.length-1.... because not counting indexes
 			
 			 String[] str1=str11.split(" ");
 			 System.out.println(str1.length);
 			 String[] str2=str22.split(" ");
 			 System.out.println(str2.length);
 			 
 			 String[] str3=str33.split(" ");
 			 System.out.println(str3.length);
 			
// 			 // THEREFORE
// 			 str33= str33.replaceAll(" ", "");
// 			 System.out.println(str33);
// 			 NOW DONT INVOLVE IN THIS THINGS....
 			 
 			                                                            */
 System.out.println("12)************* Java Program to remove all white spaces from a String");			 
 /*			 String str="i am removing  all the white Spaces";
 			 str=str.replaceAll(" ","");     // replaceAll string to string form string...replace() char to char from string
 			 System.out.println("the ANSWER is  "+str);
 
 																		*/
 
 System.out.println("13)************  java program to print first letter of each word in string?");	        
 		/*		String str="job seeker coder my name is";
 				String[] strtoarray= str.split(" ");
 				System.out.println(Arrays.toString(strtoarray));
 
 				char a;  
 
 				for(int i=0;i<=strtoarray.length-1;i++) {
 					a=strtoarray[i].charAt(0);
 					System.out.println(a);                     
 				}                                           */
 
 System.out.println("14)************  java program to capitalize each word in string?");
 
 	/*		String str="job seeker coder my name is";
 			 str =str.toUpperCase();
 			System.out.println(str);                  */
	
	        
 
 System.out.println();	        	
 System.out.println();	        	
System.out.println("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");	        	
System.out.println("15)************  java program to capitalize first letter of each word in string?");	        
/*			String sr="job seeker coder my name is";
			String str="job se3434ker co*&%der my name is";
			
			str=str.toLowerCase();           //****************** because you use -32.
			
			String[] strtoarray= str.split(" ");
	//        System.out.println(Arrays.toString(strtoarray));
	        
	        char a;  
	        
	        for(int i=0;i<=strtoarray.length-1;i++) {
	        	
	        	a=strtoarray[i].charAt(0);
	          
	        	int s =(int)a;                    //   if symbol or numbers present.
	        	if(s>96 && s<123)  {              // if symbol or numbers present.                           
	        int b=(int)a-32;
	       
	        char d=(char) b;
	        
	        
	     //  no need of converting this.. 	String c=String.valueOf(d);
	        	
	        	
	        	// System.out.println(d);
	      strtoarray[i] = strtoarray[i].replace(strtoarray[i].charAt(0), d); }
	                                                                           
	        	System.out.print(strtoarray[i]+" ");
	        //	System.out.println(Arrays.toString(strtoarray[i]));
	        	  
	        }
	        
	                                                                               */
	        
	        
	        System.out.println();     			
	        	
	        		
System.out.println("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");	        		
System.out.println();	        	
System.out.println();	        	
	        
 			
 
System.out.println("16)****half*******  to print the highest occurred character in a String?");
/* 			 String str= "cdabcabdaytxtats2ssa";
             char [] charstr= str.toCharArray();
             int count;  int k=0;
             int[]a= new int[charstr.length-1];
             k--;
             for(int i=0;i<=charstr.length-2;i++) {
            	 count=1;
            	 for(int j=1+i;j<=charstr.length-1;j++) {
            		 if(charstr[i]==charstr[j]) {
            			 count++;
            			 charstr[j]=' ';
            		 }
            	 }if(count>1 & charstr[i] != ' ') {
            		 k++;
            		 a[k]=count;
            		 System.out.println(charstr[i]+" count is "+ count);
            	 }
             }		 
            		
//            INCOMPLETE...... BUT Q SAY ONLY print the highest occured 
//            character(may be with no. of times)                                */



		                                                                                      



System.out.println();
System.out.println();
System.out.println("**********************************************************************");
System.out.println();
System.out.println("********.... QUESTION DONE BY HELP...************");
System.out.println("********.... SO PRACTICE THEM MORE (!= ratna)");
System.out.println();


System.out.println("17)************** How do you check if two strings are anagrams of each other?");		                                                                    
//Anagram String--An anagram of a string is another string that contains the same characters, 
//               only the order of characters can be different. For example, �abcd� and �dabc� are an anagram of each other.
//               Explanation: All characters of �listen� and �silent� are the same.	
		
		
			//  XX	String str="how is the tea who is coming woh woh";  XX
/*				String str1="listen";  //                      // or String str1="listen i am coming";
				String str2="silent";  // !="silent  "      // or String str2="silent ma i comign";
			                           	String str3="LISent";
		                        		String str33=str3.toLowerCase();  // if not store in str33 then temporary change...earlier also that half question

		         // change string to char array to sort.
				char [] char1=str1.toCharArray();
				char [] char2=str2.toCharArray();
			                        	char [] char3=str33.toCharArray();     

			    // char [] ko sort krdiya.                    	
				Arrays.sort(char1);
          //      System.out.println(Arrays.toString(char1));
                Arrays.sort(char2);
                Arrays.sort(char3);
                // change char[] to string..to use string methods......by new keyword only possible
                String st1=new String(char1);
            ///////    System.out.println(char3);                   //  see the difference...now clear fruits wala doubt..
            ///////    System.out.println(Arrays.toString(char3));          
                String st2=new String(char2);
              ////////////  char aaa= 'b';   int bbb=200;        //only char[] to String..******** not int or char *******V.IMP
                String st3= new String(char3);    
         //       System.out.println(st3);
                
                // now use string methods
                if(st1.equals(st2)) {
                	System.out.println(str1+" and "+str2 +" are anagrams to each other");
                }
                else {
                	System.out.println(str1+" and "+str2 +" are not anagrams to each other");
                }
              System.out.println();
                                      if(st1.equals(st3)) {// dont use equalsignorecase because LISent after sort become ILSent and lisent become eilnst.
                                    	                   //therefore convert in lowercase then store in another string then use equals method..dont directly use equalsignorecase. because character position changes
                                    	  System.out.println("if interviewer says case sensive also take then say ");
                                         System.out.println(str1+" and "+str3 +" are anagrams to each other");
                                      }
                	                                         
                                                             */              
                
                
                
                
                
//         H E L P-----{{{{{{{{{{{{{{[
                
   System.out.println("18)########## to sort a string#########33");             
 
               System.out.println("             Using the Arrays.sort() method");
               
 /*         String[] fruits = {"Apple", "Orange", "Banana", "Grape"};

       // System.out.println("Before sorting:");
       //System.out.println(Arrays.toString(fruits));

        Arrays.sort(fruits);

      //System.out.println("After sorting:");
        //adi if--System.out.println((fruits));-----output=[Ljava.lang.String;@762efe5d..i.e.hexadecimalvalue
        System.out.println(Arrays.toString(fruits));        // got it why--fruits is a string array ...so need Arrays.toString
                                                            //             while char3 is a string ....so directly print
         													//    but to print in array format Arrays.toString must be.
        
    */
            		System.out.println("            using the collection.sort method ");
/*
        		  ArrayList<String> fruit = new ArrayList<>();
        	        fruit.add("Apple");
        	        fruit.add("Orange");
        	        fruit.add("Banana");
        	        fruit.add("Grape");

        	        System.out.println("Before sorting:");
        	        System.out.println(fruit);

        	        Collections.sort(fruit);

        	        System.out.println("After sorting:");
        	        System.out.println(fruit);                   }}}}}}}}}}}}}}}}}}}}}}}}}}    */


                                      					
                                      
  System.out.println();                                    
 System.out.println("19)************** How do you count a number of vowels and consonants in a given string?");                                    
     /*               String str ="hi i am Aditya YADUWANSHI";               
                      str =str.toLowerCase();   // yes u can ,no need to create and store from another String.             
                    System.out.println(str);     // else we need to compare with uppercase AEIOU also.             
                                      
                  int vowelCount=0; int conCount=0;                    
                  char[] strchar=str.toCharArray();
              ////      System.out.println(strchar);   just yuhi here no use  
              ////      System.out.println(Arrays.toString(strchar));    not even 1%.             
                                      
                   for(int i=0;i<=strchar.length-1;i++) {
                	   if(strchar[i]=='a'||strchar[i]=='e'||strchar[i]=='i'
                		   ||strchar[i]=='o'||strchar[i]=='u') {
                		   
                		   vowelCount++;
                		   
                	   }
                	   else if(strchar[i]>='a' && strchar[i]<='z') {
                		   conCount++;  // only else nhi krskte...because if spaces or any symbol or no. come then count as consonant.
                	   }
                   }
                   System.out.println("the no. of vowels are : "+vowelCount); 
                   System.out.println("the no. of consonants are : "+conCount);
                                                                                    */
                                      
System.out.println("20)*************** How do you convert a given String into int ?");                                      
/*       System.out.println("** BY Integer.parseInt() **");                               
                     String str="400";                 
                     int i=Integer.parseInt(str);   //converting string to arry=ay            
                                      
                     System.out.println(str);                 
                     System.out.println(i);                
                     System.out.println(str+200);                 //int datatype or Integer here both correct
                     System.out.println(i+200);                 
                                      
                                      
       System.out.println("** BY Integer.valueOf() **");                               

       				int j =Integer.valueOf(str);  
       				System.out.println(j);
       				System.out.println(j+300);
       				System.out.println(str+300);                                  */
       				
       				
System.out.println("21)*************** how do you convert a given integer to string");       				
//We can convert int to String in java using String.valueOf() and Integer.toString() methods
		/*	System.out.println("** BY Integer.valueOf() **"); 
       				int i= 200;
       				String str= String.valueOf(i);
       				System.out.println(i+100);
       				System.out.println(str+100);
       				
       		System.out.println("** BY Integer.toString() **"); 		
       				String str2= Integer.toString(i);
       				System.out.println(i+100);
       				System.out.println(str2+100);                */
       				
       				
 System.out.println("22)*************** How do you check if two strings are a rotation of each other?");      				
  // String rotation refers to moving the characters of a string forward or backward, making it change its ((index position)).     				
  //     ***		AND++  THE LENGTH OF BOTH STRING SHOULD BE SAME I.E. str1 & str2 (not updated str1 ..its not possible also)
 
 
 
// 		Input: S1 = ABCD, S2 = CDAB
//		 Output: Strings are rotations of each other
//
//		 Input: S1 = ABCD, S2 = ACBD
//		 Output: Strings are not rotations of each other   
 
 
 		/*			String str1="Abcde";
       				String str2="bcdeA";
       				// means if str2 contains in (str1+str1)i.e.when rotation....chechked strings,,,,,
       				
       				if (str1.length() != str2.length()) {
       					System.out.println(str1+" & "+str2+" are not rotaion to each other.");
       				}
       				
       				else  { str1=str1+str1;    // for console store it in another name variable..like strnew..because now str value change.
       						if(str1.indexOf(str2) != -1) {	  // if dont have then indexOf return -1 output.
       						//if((str1.contains(str2))) { also works correct.
       							System.out.println(str1+" & "+str2+" are  rotaion to each other.");
       						}
       						
       						else {
       							System.out.println(str1+" & "+str2+" are not rotaion to each other.");
       						}
       						
       				}
       				                                                          */
 System.out.println("23)*************** How to swap two String variables without third variable");
 		/*			String swap1= "adi";
 					String swap2= "ankit";
 
 					swap1= swap1+swap2;
 					swap2=swap1.substring(0,swap1.length()-swap2.length());      // (include,not include)((0,5))
 					System.out.println(swap2);
 
 					swap1=swap1.substring(swap2.length());             //((3)) i.e include ---ankit if 2 then iankit
 					System.out.println(swap1);
                                                                 */
 
 
System.out.println("24)**************     How to swap two String variables with using third variable"); 
		/*			String swap1= "adi";
					String swap2= "ankit";
 
					String temp= swap1;
					swap1=swap2;
					swap2= temp;
					System.out.println(swap1);
					System.out.println(swap2);                 */
       				
       				
System.out.println("25)************* DIDNT GET jsvs program to verify that string is immutable");       				
       				

/*    String st1 = "Java";                                       //	The term "immutable string" in Java refers                                    
    String st2 = "Java";  									  // ,to a string object that cannot be altered
    System.out.println("Before Modification in st1");  		  //  but the reference to the object can be changed.
    StringTopInterviewQuestio.referenceCheck(st1, st2);  
    st1 = "ava";  
    System.out.println("After Modification");  
    referenceCheck(st1, st2);  										*/							
  
 System.out.println("26)*************** Java program to find the percentage of uppercase, lowercase, digits and special characters in a string?");
 					
 		/*			String str="India is my country 100%";
       				int totalChar=str.length();
       				int uppercase=0;
       				int lowercase=0;
       				int digits=0;
       				// int specialCharacter=0;   
       				int others=0;                // include space +all(not above mention)
       				
       				for (int i=0;i<=str.length()-1;i++) {
       					char ch=str.charAt(i);  
       					if(Character.isUpperCase(ch)) {            // Character--java,lang package
       						uppercase++;                           //The Character class wraps a value of the primitive type char{{only}} in an object.
       					}                                          //An object of class Character contains a single field whose type is char.
       					else if(Character.isLowerCase(ch)) {
       						lowercase++;
       					}
       					else if(Character.isDigit(ch)) {              //if(Character.isSpaceChar(ch)){ then counts spaces. }}
       						digits++;
       					}
       					//else if(Character.others) {
       					else {
       						others++;
       					}	
       					
       				}                                                                      */
       					System.out.println("27)||||>>>>>> if ask no. of uppercase ,   ,   ,  ..THEN STOP HERE");
       				System.out.println("||||>>>>>>  if ask to find percentage....might come in decimal vvvv.less chances ***");
       				
  /*     				double uppercasePercentage = uppercase*100 /totalChar;
       				double lowercasePercentage = lowercase*100 /totalChar;
       				double digitsPercentage = digits*100 /totalChar;
       				double othersPercentage = others*100 /totalChar;
       				System.out.println("uppercase percentage in a String is "+uppercasePercentage+"%");
       				System.out.println("lowercase percentage in a String is "+lowercasePercentage+"%");
       				System.out.println("   digits percentage in a String is "+digitsPercentage+"%");
       				System.out.println("   others percentage in a String is "+othersPercentage+"%");
       				
       				
       																							*/
 System.out.println("T*H*E*O*R*Y***** How to Optimize Java String Creation?");    				
       				//How to optimize string creation? By using string literals.
 					//Hence, String creation using literals take less time.
       				
       				
  System.out.println("28)************ How to convert java String to Date in java?");   				
       		//To convert a yyyy mm dd format string to a Date in Java, use SimpleDateFormat with 
  				// pattern yyyy MM dd and parse the string into a Date object.		
       				
  /*     			String stringDate="3-04-2024";           // - or / ....both works       //"any format but mention same"
       			Date date = new SimpleDateFormat("dd-MM-yyyy").parse(stringDate);      //mm---shows 3jan always
       				
       		//	The class Date represents a specific instant in time, with millisecond precision
       			
       				System.out.println(date + "  "+stringDate);  	 //Wed Apr 03 00:00:00 IST 2024  3/04/2024
       				System.out.println(date);// answer			 	 //Wed Apr 03 00:00:00 IST 2024  
       				System.out.println(stringDate);					  // 3/04/2024
       				
       		//if--Date date = new SimpleDateFormat(stringDate).parse(stringDate);		//thu jan 01    wrong
       				
  																						*/
       				
       				
 System.out.println("29)************* {{not practice}} How to convert a byte array to String? (solution)  ");      				
 
 /*
 byte[] byteArray = { 'T', 'E', 'C', 'H', 'N', 'O','L','O','G','Y'}; //byte array of characters  
 byte[] byteArray1 = { 84, 69, 67, 72, 78, 79, 76, 79, 71, 89};    //array of ASCII values   
 String s = new String(byteArray);               //converts byteArray to String  
 String str = new String(byteArray1);  
 System.out.println(s);  
 System.out.println(str);                   */
       				
       				
 System.out.println("30)************* How to convert numeric String to an int?");     				
       		//  chutiye its means convert string to int.......ofcourse if u convert in int means its numeric string..
 			//  u done in above question already ..only one word change and u give up and see solution ....aise attitute se life mai kuch nhi hoga.
       				
 System.out.println("31)*************  How to convert an Array to String in Java?");      				
 /*      System.out.println("||||>>>>>> by Using String Class Constructor");				
       				
       char[] ch = {'w', 'e', 'l', 'c', 'o', 'm','e'};  
     
       
       		String charstring = new String(ch);  
       		//prints the string  
       		System.out.println(charstring);		
       				
       System.out.println("||||>>>>>> Using valueOf() Method");				
       		String str =new String();		
       		String charstr = str.valueOf(ch); 		
       		System.out.println(charstr);		
       	// there are several methods....like str.copyValueOf(ch);  etc..					*/
			
       				
 System.out.println("32)*********** Write a java program to tOGGLE each word in string? ");      				
    // tOGGLE each word means----first letter of each word lowercase and rest uppercase.   				

 	//We can tOGGLE each word of a string by the help of 
 	//split(), toLowerCase(), toUpperCase() and substring() methods.
 
 
 /*			String str="my NAME is Aditya yaduwanshi";		
       		String[]words = str.split(" ");
       		//	System.out.println(Arrays.toString(words));	
       				
       		for(int i=0;i<=words.length-1;i++) {
       			//String first =words[i].charAt(0);    type mismatch cannot convert from char to string.
       			
       		//	String first=words.substring			wrong..
       		}
 
 
       		String toggle="";  
       	    for(String w:words)        // only not understand this line..
       	    {  
       	        String first=w.substring(0,1);  
       	        String afterfirst=w.substring(1);  
       	        toggle+=first.toLowerCase()+afterfirst.toUpperCase()+" ";  
       	        
       	        
 // VERT IMPORTANT......toggle += ____    means....toggle = toggle+ _______     	        
       	//   toggle=toggle + first.toLowerCase()+afterfirst.toUpperCase()+" ";  
       	        //  toggle = first.toLowerCase()+afterfirst.toUpperCase()+" ";    output---yADUWANSHI
       	        
       	    }
       	    	toggle =toggle.trim();    
       	    	System.out.println(toggle);									*/
 
 
 System.out.println("33)*********** Write a java program to reverse tOGGLE each word in string? "); 
 
 /*
 String str="my NAME is Aditya yaduwanshi";		
 String[]words = str.split(" ");
 String reverseToggle="";  
 for(String w:words)                       // understand this line ...main concept
 {  
     StringBuilder sb=new StringBuilder(w);  //    ''   ''    ''
     sb.reverse();  							// ''   ''    ''
     String first=sb.substring(0,1);  
     String afterfirst=sb.substring(1);  
     reverseToggle+=first.toLowerCase()+afterfirst.toUpperCase()+" ";  
 } 
     reverseToggle = reverseToggle.trim(); 
     System.out.println(reverseToggle);	     			       */	
 
 //System.out.println(atoi() converts an ascii character array to an integer itoa() converts an integer to a character array.);
 
 
 System.out.println("*******************************************************");
 System.out.println("*******************************************************");
 System.out.println("******************************************************");
 System.out.println("*******************************************************");
 System.out.println("*******************************************************");
 
 
 System.out.println("34)**************  by own...How do you check if a string contains only digits? ");
 /*					String str="mine help";
 				    char[] strchar=str.toCharArray();
 				    int count =0;
 				    for(int i=0;i<=str.length()-1;i++) {
 	// wrong			    	if(strchar[i]>=0 && strchar[i]<=9) {  // condition only in &&....if || then shows false output...because char to int convert
 	// because Ascii value of 0=48 & 9=57		    	
 				    	if(strchar[i]>=48 && strchar[i]<=57) {
 				    		count++;
 				    		System.out.println("string contains digits");
 				    		break;
 				    	}
 				    }
 				            if(count==0)
 				    		System.out.println(" string not contains digits");          */
 				    	
 	System.out.println("35) @@@@@@@ ANY QUESTION RELATED TO DIGITS IN STRING done by this method @@@@@@@@@ ");			    		
 	
/* 	System.out.println("****full*******  to print the highest occurred character in a String?");
 	 String str = "grass is greener on the other side";  
     int[] freq = new int[str.length()];  
     char minChar = str.charAt(0), maxChar = str.charAt(0);  
     int i, j, min, max;  //(( beacause i & j used in later also))
     
     char string[] = str.toCharArray();
     
     for(i = 0; i < string.length; i++) {  
         freq[i] = 1;  
         for(j = i+1; j < string.length; j++) {  
             if(string[i] == string[j] && string[i] != ' ' && string[i] != '0') {  
                 freq[i]++; 
                 string[j] = '0';  
             }  
         }  
     }
     min = max = freq[0];  
     for(i = 0; i <freq.length; i++) {  
    	 if(min > freq[i] && freq[i] != '0') {  
             min = freq[i];  
             minChar = string[i];  
         }  
    	 
    	    if(max < freq[i]) {  
                max = freq[i];  
                maxChar = string[i];  
            }  
     

            System.out.println("Minimum occurring character: " + minChar);  
            System.out.println("Maximum occurring character: " + maxChar);                        
        }                                                                         */
     

 					
 /*
  

20) How to sort String on their length in Java? (solution).... ASKING HOW TO SORT STRING ARRAY.....done



16) Write a program to check if a String contains another String ?.......now done
String name="what do you know about me";  
System.out.println(name.contains("do you know"));   // TRUE
System.out.println(name.contains("about"));  		// TRUE
System.out.println(name.contains("hello"));  		// FALSE


System.out.println("****half******* to find maximum occuring character in a String");       //chutiye both question are same..
System.out.println("****half*******  to print the highest occurred character in a String?");  // question tho read kro...doing same mistake fromn 5years


 



  */
// System.out.println();
// System.out.println();
 System.out.println("************ simplilearn....reverse string using reverse method(string buffer)");
 
   /* 
    String input = "Independent my name is game aytida";
 	StringBuilder stringBuildervarible = new StringBuilder();
    stringBuildervarible.append(input);
    stringBuildervarible.reverse();
    System.out.println( "Reversed String  : " +stringBuildervarible);
 				
 																			*/
 
 
 // 19) Write a program to find the longest palindrome in a string? (solution).............AFTER FULL JAVA(( != JAVA PROGRAMING)).............
 //15) How to check if a String is a valid shuffle of two String? (solution).......not done by string only..by + hashmap also
 //How do you find the length of the longest substring/sequence without repeating characters? (solution) various similar acc to given question see.
 //How do you find all the permutations of a string?........complicated hai.....let see later.
 //****  How can a given string be reversed using recursion?".......confusing at very last..
 //How can a given string be reversed without using a library method?.........at very last..
       				
    
  
    System.out.println();System.out.println();System.out.println();System.out.println();

    System.out.println(" **********************************************************");
    System.out.println();
    System.out.println("**** Q NOTES  ***");
    System.out.println();
    
    System.out.println("1) WAJP to swap 1st word to last & last word to 1st--2 LOGIC");
       		/*					Scanner s=new Scanner(System.in);
  	     						System.out.println("enter the given sentence to swap");
  	     						
  	     						
  	     						
												//    		    ************************ String str=s.next();
												//  	 						        
												// 						        for sentence/liine---s.nextLine();
												//  	     						
												//  
												 
												  	     																			
  	     						String str=s.nextLine();
  	     						
    		//					String str="my name is aditya";
    							String [] Sarray=str.split(" ");
    							String first=Sarray[0];
 //   							System.out.println(first);
    							String last=Sarray[Sarray.length-1];
  //  							System.out.println(last);
    							String rev="";
    							for(int i=0;i<=Sarray.length-1;i++){
    								if(i==0) {
    									rev=rev+last+" ";
    								}
    								else if(i==Sarray.length-1) {
    									rev=rev+first+" ";
    								}
    								else {
    									rev=rev+Sarray[i]+" ";
    							}
    							}
    							System.out.println(rev);				*/	
    
    							
						/*		        Scanner s=new Scanner(System.in);						// 2nd logic
										System.out.println("enter the given sentence to swap");     
										String str=s.nextLine();
										String [] Sarray=str.split(" ");
										String rev="";
										String temp=Sarray[0];
										Sarray[0]=Sarray[Sarray.length-1];
										//String temp=Sarray[0];  if this line then, not work.
										Sarray[Sarray.length-1]=temp;
										for(int i=0;i<=Sarray.length-1;i++) {
											rev= rev +Sarray[i]+" ";
										}
										System.out.println(rev);						*/
    
    							
    System.out.println("2) pattern j ja jav java");
    
    		/*							String str="JAVA";					// ADI
    									char []s=str.toCharArray();
    									for(int i=0;i<s.length;i++) {
    										for(int j=0;j<=i;j++) {
    											System.out.print(s[i]+" ");
    										}
    										System.out.println();
    									}
																							*/
    									
    		/*							String str1="JAVA";
    									for(int i=0;i<str1.length();i++) {
    										char ch=str1.charAt(i);
    										for(int j=0;j<str1.length();j++) {
    											if(i>=j)
    												System.out.print(ch+" ");
    										//	else
    											//	System.out.print("  ");
    										//}
    										System.out.println();
    									}
    									}													*/
    
    		/*							String str2= "JAVA";
    									for(int i=0;i<str2.length();i++) {
    										for(int j=0;j<str2.length();j++) {
    											char ch=str2.charAt(j);           // if in place of j,i then same character prints.
    											if(i>=j) {
    												System.out.print(ch+" ");
    											}
    												else
    												{
    													System.out.print("  ");
    												}
    											}System.out.println();
    											
    										}												*/
    																										
    									
    
    
    System.out.println("3) WAJP TO CHECK WHETHER THE TWO STRING ARE Anagram STRING OR NOT");
   // An anagram is a word or phrase that's formed by rearranging the letters of another word or phrase.
//    								String s1="Aditya";       and length should be same.
//    								s=s.toLowerCase();
//    								String s2
    
    		/*						Scanner sc =new Scanner(System.in);
    								System.out.println("Enter normal string");
    								String s1=sc.next();
    								s1=s1.toLowerCase();
    								System.out.println("enter the anagram string");
    								String s2=sc.next();
    								s2=s2.toLowerCase();       //adi(( because we assume anagram is not case sensitive.))
    								
    								if(s1.length() != s2.length()){
    									System.out.println(" its not an Anagram");
    								}
    								else {
    									char []ch1=s1.toCharArray();
    									char []ch2=s2.toCharArray();
    									
    									Arrays.sort(ch1);
    									Arrays.sort(ch2);
    								
    									boolean flag=false;
	    								for(int i=0;i<ch1.length;i++) {
		    									if(ch1[i]==ch2[i]){
		    										flag=true;
		    									}
		    									else {
		    										flag=false;
		    										break;
		    									}
	    								}	
		    									if(flag==true)
		    										System.out.println("its a pallindrome");
		    									else
		    										System.out.println("its not an pallindrome");
	    								 
	    							}					
	    													*/
    
    System.out.println("4) WAJP to count the given target string how many times present{occurence} in given string(sentence here)");
    				/*				Scanner sc=new Scanner(System.in);
    								System.out.println("enter the string sentence/line");
    								String s=sc.nextLine();
    								String[] s1=s.split(" ");
    								System.out.println("enter th target String");
    								String t=sc.next();
    								int count=0;
    								for(int i=0;i<=s1.length-1;i++){
    									if(t.equals(s1[i])){
    										count++;
    									}
    								}System.out.println(count);
    																		*/
    
    System.out.println("5) WAJP to print distinct character present in string/line(nextLine()) - 2nd concept");
    			/*					String s="Aditya dit come me"; //for line sc.nextLine();
    								String s1= " ";
    								for(int i=0;i<s.length();i++) {
    									char ch=s.charAt(i);
    									int count=1;
    									
    										if(s1.indexOf(ch) == -1) {
    											for(int j=i+1;j<s.length();j++) {
    	    										char ch1=s.charAt(j);
    	    										if(ch==ch1)
    	    										{
    	    											count++;
    	    										}
    											}
    						 						
    											if(count == 1) {
    												System.out.println(ch+" "+count);
    												//s1=s1+ch;  wrong not here.
    											}	
    										}s1=s1+ch;
    								}                                      */
    
    	System.out.println("            * important 4 concept *");
    
//    				1 - WITHOUT USING IF BLOCK -> OCCURENCE OF CHARACTER --> count.	
//    				2 - FOR DISTINCT CHARACTER -> if(count == 1).		to print				and also
//    				3 - FOR DUPLICATE CHARACTER -> if(count > 1) or (count != 1).				sopln statement
//    				4 - FOR TO REMOVE DUPLICATE CHARACTER -> if(count >= 1).					also change accordingly.
    	System.out.println();
    
    
    
    
    
    
    
    System.out.println("6)  WAJP to remove duplicate from string -4th concept");
			/*				    String s="Aditya dit come me"; //for line sc.nextLine();
								String s1= " ";
								for(int i=0;i<s.length();i++) {
									char ch=s.charAt(i);
									int count=1;
									
										if(s1.indexOf(ch) == -1) {
											for(int j=i+1;j<s.length();j++) {
												char ch1=s.charAt(j);
												if(ch==ch1)
												{
													count++;
												}
											}
												
										//	if(count == 1) { not here
											if(count >= 1) {
												// System.out.println(ch+" "+count); not here
												System.out.println(ch);
											}	
										}s1=s1+ch;
								}   						  		*/
							    
    System.out.println("7) WAJP to print duplicate character from given string -3rd concept");
			/*				    String s="Aditya dit come me"; //for line sc.nextLine();
								String s1= " ";
								for(int i=0;i<s.length();i++) {
									char ch=s.charAt(i);
									int count=1;
									
										if(s1.indexOf(ch) == -1) {
											for(int j=i+1;j<s.length();j++) {
												char ch1=s.charAt(j);
												if(ch==ch1)
												{
													count++;
												}
											}
												
										//	if(count == 1) { not here
											if(count > 1) {
												// System.out.println(ch+" "+count); not here
												System.out.println(ch);
											}	
										}s1=s1+ch;
								}   									*/
    
    System.out.println("8) WAJP to remove OO from the given string--OOabc");
    			/*				String S="00abc";
    							for(int i=0;i<S.length();i++) {
    								char ch=S.charAt(i);
    								if(ch != '0') {
    									System.out.print(ch);
    								}
    							}                                */
    							
    System.out.println();
    System.out.println("*********");
    System.out.println("9) WAJP to convert entire string lowercase to uppercase method without using toUpperCase()");
    					/*		Scanner s=new Scanner(System.in);
    							System.out.println("enter the word to convert");
    							String str =s.next();
    							for (int i=0;i<str.length();i++){
    								char c=str.charAt(i);
    								if(c>='a' && c<='z') {
    									int num=c-32;
    									char c1=(char)num;
    									System.out.println(c1);
    								}
    								else
    									System.out.println(c);
    							}														*/
    
    
    System.out.println("10) WAJP to convert entire string uppercase to lowercase method without using toLowerCase()");
    
    				/*			Scanner s=new Scanner(System.in);
    							System.out.println("enter the word");
    							String str=s.next(); 
    							String rev="";   //Adi
    							for(int i=0;i<str.length();i++) {
    								char c=str.charAt(i);
    								if(c>='A' && c<='Z') {
    									int num=c+32;
    									char c1=(char)num;
    									System.out.println(c1);
    									rev=rev+c1;  //Adi
    								}else {
    									System.out.println(c);
    									rev=rev+c;  //Adi
    								}
    							}System.out.println(rev);  //V.good ADI
    								s.close();                              */
    System.out.println("11) WAJP to reverse the String");
    
    		/*					Scanner s =new Scanner(System.in);
    							System.out.println("enter the word");
    							String rev=" ";//""same
    							String str=s.next();
    							for(int i=0;i<str.length();i++) {
    								char c=str.charAt(i);
    								rev=c+rev;
    							}System.out.println(rev);
    							s.close();									 */
    
    System.out.println("12) WAJP to check whether the given string is pallindrome or not--2 LOGIC");
    
    				/*			Scanner s =new Scanner(System.in);
    							System.out.println("enter the word");
    							String str=s.next();
    							String rev="";
    							for(int i=0;i<str.length();i++) {             // 	WITH for LOOP
    								char c=str.charAt(i);
    								rev=c+rev;
    							}
    							if(rev.equalsIgnoreCase(str)) {
    								System.out.println("word is pallindrome");
    							}else
    								System.out.println("word is not pallindrome");
    							s.close();									*/
    
    				/*			String str="123aba321";										// 2nd Approach
    							//String rev="";
    							int temp=0; int temp1=str.length()-1;
    							boolean flag=false;											// != WITHOUT loop , its while LOOP.
    							while(temp<=temp1) {
    								if(str.charAt(temp)==str.charAt(temp1)) {
    									temp++; temp1--;
    									flag=true;
    								}else {
    									flag=false;
    									break;
    								}
    							}
    							if(flag==true)
    								System.out.println("String is pallindrome");
    							else
    								System.out.println("String is not pallindrome");  */
    
    System.out.println("13) WAJP to count vowels ,consonants ,special characters and numbers in the given string");
    
    				/*			Scanner s=new Scanner (System.in);
    							System.out.println(" enter the String");
    							String str=s.next();
    							//****************************************
    							str=str.toLowerCase();   //**************     // now its perfectly correct
    							int vowels=0;int consonant=0;int number=0;int character=0;
    							for(int i=0;i<str.length();i++) {
    								char  c=str.charAt(i);
    								//if(c=='a'||c=='e'||c=='i'||)  lengthy approach + not coorect
    								if(c>='a' && c<='z') {
    									if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
    										vowels++;
    									}else {
    										consonant++;
    									}
    								}
    								else if(c>='0'&&c<='9') // or 48,58 in int. 
    									number++;
    								else
    									character++;
    							}System.out.println(vowels+","+consonant+","+number+","+character);
    							s.close();									*/
    
    System.out.println("14) WAJP to seperate alphabets and numbers in the given string");
    
	    		  /*			Scanner s =new Scanner(System.in);
	    						System.out.println("enter the String");
	    						String str=s.next();
	    						str=str.toLowerCase(); //**************************** v.imp step.
	    						String alpha=""; // not ask count int alpha=0;
	    						String num="";
	    						for(int i=0;i<str.length();i++) {
	    							char c=str.charAt(i);
	    							if(c>='a'&& c<='z')
	    							// not ask count	alpha++;
	    								alpha=alpha+c;
	    							else if(c>='0'&&c<='9')
	    								num=num+c;
	    						}String answer=alpha+num;
	    						System.out.println(answer);
	    						s.close();									*/
    						
    System.out.println("15) WAJP to count alphabets and numbers in the given string");
    						    
    				/*			Scanner s =new Scanner(System.in);
    							System.out.println("enter the String");
    							String str=s.next();
    							int alpha=0; int num=0;
    							str=str.toLowerCase();                       // now correct
    							for(int i=0;i<=str.length()-1;i++) {
    								char ch=str.charAt(i);
    								if(ch>='a'&& ch<='z'){
    									alpha++;
    								}
    									else if(ch>='0'&&ch<='9') {
    									num++;
    								
    								}
    							}
    							System.out.println(alpha+" & "+num);         */
    							
    
    System.out.println("16) WAJP to count uppercase & lowercase character in the string");
    
    			/*				Scanner s =new Scanner(System.in);
								System.out.println("enter the String");
								String str=s.next();
								int uppercase=0; int lowercase=0;
								for(int i=0;i<=str.length()-1;i++) {
									char ch=str.charAt(i);
									if(ch>='a'&& ch<='z'){
										lowercase++;
									}															// after space dont read..
										else if(ch>='A'&&ch<='Z') {
										uppercase++;
									
									}
								}
								System.out.println(uppercase+" & "+lowercase);      */
								
								
				/*				Scanner s =new Scanner(System.in);
								System.out.println("enter the String");         // enter String not sentence.
								String str=s.next();
											//								
											//			for space mai bhi count properly i.e string nhi 					
											//				we are giving liine/sentence...
											//								
											//							String str=s.nextLine(); use karo	
											//								
											//							then, count after space also..*******
								
								char [] str2=str.toCharArray();
								int uppercase=0; int lowercase=0;
								for(int i=0;i<=str.length()-1;i++) {
									char ch=str2[i];							//**** TRY ALL NOW ALSO AFTER SPACE ,NOT COUNTING.
									if(str2[i]>=97&& str2[i]<=122){
										lowercase++;
									}															
										else if(str2[i]>='A'&&str2[i]<='Z') {
										uppercase++;
									
									}
								}
								System.out.println(uppercase+" & "+lowercase);      			*/
								
								
    System.out.println("17) WAJP to reverse each & every word present in the given string--2 LOGIC");
    
    //          Done above 1st question 
              // no its a different question..
    							
    	/*						String S="Happy holi all";
    							String [] s1=S.split(" ");
    							//String rev="";
    							String rev2="";
    							for(int i=0;i<s1.length;i++) {
    								String str=s1[i];
    								
    								String rev="";    // correct is person nai notes mai wrong written
    								  
    								for(int j=0;j<str.length();j++) {
    									char ch=str.charAt(j);
    									rev2=ch+rev2;
    								}
    								rev2= " "+ rev2;//+" "+rev2;OR by only one variable also..							
    										
    							}System.out.println(rev2);    */
    
    																							// WITHOUT split method.
    
    
    /*							String s= "Happy holi to all";
    							s=s+" "; 
    							// if we give space after the word then only it will reverse
    							// the given word or else it will not go.
    							String str=" "; String rev="";
    							for(int i=0;i<s.length();i++) {
    								char ch=s.charAt(i);
   COPY FROM NOTES 								if(ch !=' ') {
    INCOMPLETE HAI 									str=str+ch;
      IGNORE KRO.							}
    								else {
    									for(int j=str.length()-1;j>=0;j--) {
    										char ch1=str.charAt(j);
    										rev=rev+ch1;
    										}
    										rev=rev+" ";
    										str="";
    									}
    							}                                   */
    
    System.out.println("18) WAJP to count the given target string how many times present in the string");
    
    
    System.out.println("19) WAJP to convert each word first letter should be uppercase & remaining lowercase");
    
    
    System.out.println("20) WAJP to count the occurence of character present in the given string");
    		/*					String s="aditya";
    				    	//	int count=1;     wrong not here
    							for(int i=0;i<s.length();i++) {
    								char ch=s.charAt(i);
    								int count=0;  // only here logic works 
    								
    								
    								for(int j=0;j<s.length();j++) {
   I N C O M P L E T E 								
   										char ch1=s.charAt(j);
    									String unique="";
    									unique=unique+ch1;
    									
    									if(ch==ch1) {
    										if(unique.contains(ch1)) {
    											
    										}
    										count++;
    									}
    								}System.out.println(ch+" - "+count);
    							}
   
    								 					*/
    			
    
    	/*						String s="Aditya is Adi";// use sc.nextLine();
    							String s1="";
    							for(int i=0;i<s.length();i++) {
    								char ch=s.charAt(i);
    								int count=1;
    								
    								if(s1.indexOf(ch) == -1) {
 //   C O M P L E T E						
    									//we are taking one empty string s1.we are comparing with s,
    									//if the fetched character is present in the empty string means
    									//it will give -1, if not it will give 1.
    									// 1 == -1,it will terminate the loop.
    									// Adi have u forgot the indexOf() property,then revise.
    									for(int j=i+1;j<s.length();j++) {
    										char ch1=s.charAt(j);
    										if(ch==ch1)
    										{
    											count++;
    										}
    									}
    									System.out.println(ch+" "+count);
    								} s1=s1+ch;
    							}                                            */
    							
    
    
    
	}
    
    
    
    
  				
   



public static void referenceCheck(Object x, Object y) {  
    if (x == y) {  
        System.out.println("Both pointing to the same reference");  

    } else {  
        System.out.println("Both are pointing to different reference");  
    } 
}

    
    
    
} 




