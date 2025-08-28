import java.util.ArrayList;
import java.util.Vector;

public class LeetCodePractise {
	public static void main(String []args) {
/*	  int k=0;
	  int []nums= {1,1,2};
      for(int i =0;i<nums.length;i++){
           for(int j=i+ 	1;j<nums.length;j++){
               if (nums[i]==nums[j])
               {
            	  int []a =new int[nums.length];;
            	   
            	   
            	   
            	   
            	   
            	   
            	   
            	   
            	   
         
            	   
            	   
            	   
            	   
            	   
            	   
        
                   k++;
               }
           }
     
   }
      
       k=nums.length-k;
       System.out.println(k);              */
       
       
       
/*        int[]nums = {8,1,2,2,3};
        int k=0; int m=-1;
        int []output = new int[nums.length];
        
        for(int i=0;i<=nums.length-1;i++){
             m++;
             k=0;
            for(int j=0;j<=nums.length-1;j++){
                    
                if(nums[i]>nums[j]){
                    k++;
                    
                }
                                                               // PASSED
                
             

            } System.out.println(k);
            output[m]=k;
  //            System.out.println(m); 
            
                
        }
    //    System.out.println(output[0]);             */  
        
        
   /*    String s= "hello";
		 int diff=0 ; int sum=0;
	        for(int i=0;i<=s.length()-2;i++){
	          diff=s.charAt(i)-s.charAt(i+1);            // PASSED
	          
	          if(diff<0) {
	        	  diff =-1*diff;
	          }
	       
	           sum=sum+diff;
	        }System.out.println(sum);          */
	         
         int []input = {1,2,3,4,1,2,1,1,1,2,3}; 
         int count; int verify=0;
         
         for(int i=0;i<=input.length-1;i++) {
        	 if(input[i]==0) {
        		 verify++;
        	 }
        	     if(verify>1) {
        		 System.out.println(0);
        		 break;
        	     }
         }
         
                                                      //this shows no. of duplicate arrays.
                                                      // and question is remove duplicate array in leetcode
                                                      // therefor just little add in leetcode.
        for(int i=0;i<=input.length-2;i++) {
        	count=1;
        	for (int j=i+1;j<=input.length-1;j++) {           
        		if(input[i]==input[j]) {
        			count++;
        			input[j]=0;
        		}
        	}if(count>1 & input[i]!=0) {
        		System.out.println(input[i]);
        	}
        }
        
        
        
        
        
        
        
        
    

















System.out.println("  backup for collection__List  ");

	}
}


/*
 
 
 
System.out.println("|||||||    L      I      S      T   ||||||| ");
System.out.println();

System.out.println("***********  A R R A Y    L I S T  ***********");		
ArrayList al =new ArrayList();
   al.add(10);
   al.add("hello");
   al.add(10.63);
   al.add('a');
   al.add(null);
   al.add(true);
   System.out.println(al);
   for(Object adi: al) {
	   System.out.println(adi);
   		}
System.out.println("****************************************");		
 ArrayList al2=new ArrayList(5);
   al2.add(10);
   al2.add("hello");       // by default 10...but we change..
   al2.add(10.63);         // doesnt mean its become fixed
   						   // incremental apply there...	
   al2.add("hello");
   al2.add(10.63);
   al2.add('a');

   al2.add("hello");
   al2.add(10.63);
   al2.add('a');

   System.out.println(al2);

System.out.println();		
System.out.println("***********  V E C T O R  ***********");		
Vector v=new Vector();
	v.add(v);   // output--[(this Collection)]
System.out.println(v.size());      // O/P-- 1..because till here size is 1.

	v.add("adi");
	v.add('A');
	v.add(17);             // Vector same as ArrayList...except storage & theory.
	v.add(19.33);
	v.add(false);
	v.add(null);
	v.add('A');            // it allows duplicate also.
System.out.println(v);

System.out.println();
System.out.println("*** Methode in collection ***");

	System.out.println(v.size());         //8 ( != index ).
	System.out.println(al.get(3)); 
	System.out.println(v.indexOf('A'));     //2
	System.out.println(v.indexOf(4));            // -1  ....because dont have value 4...remember take arg as value not index.
	System.out.println(v.lastIndexOf('A')); //7			

	System.out.println(v.contains('a'));   //false
	System.out.println(al.contains(10.6));    //false
	System.out.println(al.contains(10.63));   //true
	
	Vector voo =new Vector();
	System.out.println(v.isEmpty());          //false
	System.out.println(voo.isEmpty());        //true    ...dont take value or index in argument.

	
	Vector vclear=new Vector();        		
	vclear.add("adi");
	vclear.add('A');
	vclear.add(17);             

	System.out.println(vclear);            // O/P--[adi, A, 17]
	vclear.clear();  //sysou not applyied ...&...dont take value or index in argument.
	System.out.println(vclear);            // O/P---[]....every value clear.


	System.out.println(v);    //  [(this Collection), adi, A, 17, 19.33, false, null, A]
	System.out.println(v.remove(50.33));   // false.. because dont have in vector.
	System.out.println(v.remove(3));       // O/P--17....means 17  remove..
	System.out.println(v);   //  [(this Collection), adi, A, 19.33, false, null, A]
	System.out.println(v.remove(19.33));   // O/P--true...means 19.33 remove
	System.out.println(v);   //  [(this Collection), adi, A, false, null, A]
	
	


                          */
