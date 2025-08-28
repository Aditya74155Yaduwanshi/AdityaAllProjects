package aditya;

public class A_string {
	//    STRING
	public static void main(String[] args) {
		
		//******************************************** what is string
		
		
		char[] ch = {'a','d','i','t','y','a'};
		String s = new String(ch);
		System.out.println(ch); //aditya
		System.out.println(s); // aditya...string is a sequence of char values / collection
		 // string implements=char sequence interface---string,string buffer, string builder..
		//,Serializable, Comparable interface.

//two ways to create string object---by literal,,by new keyword.
		//eg by string literal
		String s1 ="welcome";
		String s2 ="welcome";// it doesnt create a new instance.
		System.out.println(s1+s2); //store in STRING CONSTANT POOL
		//eg of new keyword
		String s3 = new String("example");
		System.out.println(s3);// 
		
		//******************************************** STRING IMMUTABLE ********
		
		
	//means unmodifiable,unchangible but a new string pbject is created
	//	why???---class loader=to avoid misinterpretation
		//thread safe,security,heap space(to minimize usage in heap memory)
		//example  
		String s4="Sachin";  
		   s4.concat(" Tendulkar");//concat() method appends the string at the end  
		   System.out.println(s4);//will print Sachin because strings are immutable objects  
		
		// but now print =  String s="Sachin";  
		  s4=s4.concat(" Tendulkar");  
		  System.out.println(s4); //sachin tendulkar
		//   why string class is final===so dont overrdide its methods..
		  
		//************************************************ STRING COMPARISON ********
		  
		  
		  //1st for Authentication by equal method
		  // it compares the value by equal(),equalsIgnoreCase() return boolean.Ex
		  String a = "sachin";
		  String b = "sachin";
		  String c = "SACHIN";
		  System.out.println(a.equals(b));//true
		  System.out.println(a.equals(c));//false
		// now eg of equals Ignore Case.
		  System.out.println(a.equalsIgnoreCase(b));//true
		  System.out.println(a.equalsIgnoreCase(c));// also true ignore case.
		// 2nd for Reference matching ,,use.... ==operator---to compare refernces not values.ex
		   String d = new String("sachin");
		System.out.println(a==b);//true
		System.out.println(a==d);// false because its not for value same but for reference matching
		//however 
		System.out.println(d);//is also print sachin...but ==operator for refernce not for values compare.
		// 3rd for sorting,,,use....compareTo()...
		// for comparing values lexicographically and returns an integer value..
		//if in both string...equal then return(( 0 ))..if 1st greater then return(( positive value )) 
		//if 2nd greater then (( negative value ))..eg
		 String a1="a";
		 String a2="a";
		 String a3="c";
		 System.out.println(a1.compareTo(a2));// 0
		 System.out.println(a1.compareTo(a3));// negative
		System.out.println(a3.compareTo(a1));// positive
		
		//********************************************* STRING CONCATINATION******
		
		
		// by concat()...concat(means add) specify string to end of current string..eg
		String a4="Adi";
		String a6="Ankit";
		String a7=a4.concat(a6);
		System.out.println(a7);
		//  by +(string concatination) operator..is used to add string..eg
		String a5="adi"+"ankit";
		System.out.println(a5);
		// here... the java compiler transforms
		//String a5=(new StringBuilder()).append("adi").append("ankit").toString();  
		//The String concatenation operator can concatenate not only String
		//but primitive values also. For Example:
		String a8=20+30+"adiadi"+20+30;
		System.out.println(a8);
		// +operator by....string builder class,format(),string.join(),string joiner class,collectors.join().
		
		//************************************************** SUB STRING********
		
		
		//its a extracted part of string...****index value starts from 0.*****
		//get substring by two method..1st public string substring(int startIndex)
		// 2nd---public string substring(int startIndex,int endIndex)..ex's
		String a9 = "AnkitAdi";
		System.out.println(a9.substring(1));
		System.out.println(a9.substring(1,5));
		System.out.println(a9.substring(5));
		// startIndex is INCLUSIVE..but endIndex is EXCLUSIVE(i.e not included) 
//System.out.println(a9.substring(9));// if error in index value then show  IndexOutOfBoundException ;
		// see observation
		System.out.println(a9.substring(8));	// ****NOT ERROR***display empty.
		System.out.println(a9.substring(7));
		System.out.println(a9.substring(0,7));
		System.out.println(a9.substring(0,8));
	 //	System.out.println(a9.substring(1,9));  ERROR
		
	   //***************************************** METHODS OF STRING CLASS **********
		
		
		//*dont write value inside method**MOSTLY***
	   //its in java.lang.string class... 1st---UPPER & LOWER case()=conversion...eg
		String b1 = "adiTYA";
		System.out.println(b1.toUpperCase());
		System.out.println(b1.toLowerCase());
		System.out.println(b1);// No change in original.
		// 2nd mehod is--trim()=eliminate white spaces before & after string...eg
		String b2="   ADITYA   ";
		System.out.println(b2);
		System.out.println(b2.trim());
		// 3rd method--startsWith() & endsWith().**returns boolean ****
		String b3="ANKIT";      // check given arguments is correct or not.
		System.out.println(b3.startsWith("an")); //false because case change
		System.out.println(b3.startsWith("AN")); // true
		System.out.println(b3.endsWith("t")); //false because data casesensitive
		System.out.println(b3.endsWith("T")); //true
	    // 4th method---charAt()==it returns a character at specified index.(starts from 0)..eg
		String b4="MOUNIKA";
		System.out.println(b4.charAt(2));
	    //	System.out.println(b4.charAt(7));// error IndexOutOFBound exception.
		System.out.println(b4.charAt(6));
		//  5th method---length()=it returns length of the string..eg
		String b5="mounika";
		System.out.println(b5.length());
		//  6th intern();
//  7th valueOf()==it convert the int,long,float,double,char,boolean,char[]into STRING..eg
		int b6=10;
		String b7=String.valueOf(b6);
		System.out.println(b7);//10
		System.out.println(b6);//10
		System.out.println(b6+b7);// or (b7+b6)// 1010
		int b8=10+10;
		String b9=String.valueOf(b8);
		System.out.println(b9);//20
		System.out.println(b9+b8);//2020 not 10101010.
		System.out.println(b9+50);//2050
		// 8th--replace()==replace 1st string occurence to second string..eg
		String c1="my current status decides,my all efforts,my thinking,my dedication";
		String c2=c1.replace("my","adi");
		System.out.println(c1);
		System.out.println(c2);
		
		//******************************************** STRING BUFFER CLASS ***********
		
		
		//its same as string except used to create mutable(modifiable,changeble) string objects.
/*		//Note: Java StringBuffer class is thread-safe i.e. multiple threads cannot 
		//access it simultaneously. So it is safe and will result in an order. 
		//StringBuffer()------It creates an empty String buffer with the initial capacity of 16.
		//StringBuffer(String str)------It creates a String buffer with the specified string..
		//StringBuffer(int capacity)-------It creates an empty String buffer
		//                            with the specified capacity as length.  */
		// METHODS==1st--string buffer append() ==add given string to other string..eg
		StringBuffer sb=new StringBuffer("ADITYA");
		sb.append("YADUWANSHI");
		System.out.println(sb);// **original STRING is CHANGED**{i.e.mutable}
		// 2nd---sb insert()=it insert the string into given string at given position..eg
		StringBuffer sb1= new StringBuffer("ANKIT");
		sb1.insert(2,"aditya");  // at 2 index position
		System.out.println(sb1);  // ***ORIGINAL STRING IS CHANGED IN StringBuffer***.
// 3rd---replace()==it replace the given string FROM THE SPECIFY beginIndex & endIndex..eg
		StringBuffer sb2=new StringBuffer("ANKIT");
		sb2.replace(1,3,"adi");  //index position same concept
		System.out.println(sb2);  //inclusive,exclusive
		// 4th--delete()==delete from specified beginIndex to endIndex..eg
		StringBuffer sb3=new StringBuffer("ANKIT");
		sb3.delete(1,3);
		System.out.println(sb3);
		// 5th--reverse()==it reverse the current string..eg
		StringBuffer sb4=new StringBuffer("ADIBETA");
		sb4.reverse();
		System.out.println(sb4);
		// 6th--capacity method  ....by default capacity=16
		//7th---insure capacity method.....(old capacity *2)+2.
		
	    //*******************************************  	STRING BUilder class **********
		
		
		//it is same as string buffer(i.e. mutable) except it is non Synchronized.
		// available since JDK 1.5 AND all methods are SAME..except buffer write builder..
		
		//***************************************** STRING vs STRING BUFFER********
		
		
		//  1--	The String class is immutable    
	//	           The StringBuffer class is mutable.
	    //	2-- String is slow and consumes more memory when we concatenate 
    //             StringBuffer is fast and consumes less memory when we concatenate 
		//  2--	String class overrides the equals() method .
	//	           String buffer class not overrides the equal().
		//	4-- String class is slower while performing concatenation operation.
	//	           StringBuffer class is faster while performing concatenation operation.
		//  5-- String class uses String constant pool.	
	//	           StringBuffer uses Heap memory.
		
		//***********************************  STRING BUFFER vs STRING BUILDER*****
		
		
		// 1-- StringBuffer is synchronized i.e. thread safe. 
	//	          StringBuilder is non-synchronized i.e. not thread safE.
		// 2-- StringBuffer is less efficient.	
	//            StringBuilder is more efficient than StringBuffer.
		// 3-- StringBuffer was introduced in Java 1.0	
	//            StringBuilder was introduced in Java 1.5
		
		//*************************************** Creating Immutable Class  *****
		
		
		// by creating final class that have final datamembers.
		// we make class Immutable because....
		// 1st =-the instance variable of class is final..
		//        i.e.we cannot change value of it after create an object.
		// 2nd =-the class is final so we cannot create the sub-class.
		// 3rd =-there is no setter methods....
		//        therefore.. we cannot change the value of instance variable.
		
		//************************************* toString() ***********
		
		
		//  THIS SHOULD DONE SHOULD DONE ,LATER..
		
		
		
		
		
		
		
		
	}	
	}