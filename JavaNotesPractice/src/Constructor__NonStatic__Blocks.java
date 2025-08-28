
public class Constructor__NonStatic__Blocks {
	
/*
	
	int aa=100;
	static int bb=200;
	
	public static void main(String[] args) {
		
		int a =10;
	    int b =20;
	
	    Constructor__NonStatic__Blocks c= new Constructor__NonStatic__Blocks();
		c.add();
	//	System.out.println(c.add());    // error.println is not applicable to void..because nothing to print.
	//	System.out.println(Constructor__NonStatic__Blocks.add());// + cannot make static...,
	//	Constructor__NonStatic__Blocks.add();   //cannot make static reference.....,
		
				System.out.println();
		
		System.out.println(a);
	//	System.out.println(c.a);         // error..a cannot be resolved or is not a field
    //	System.out.println(Constructor__NonStatic__Blocks.a);//a cannot be resolved or is not a field
	//	System.out.println(aa); ////Cannot make a static..
		   // means non static variable  ko direct main() mai nhi likhskte.
		System.out.println(c.aa);	
	//	System.out.println(Constructor__NonStatic__Blocks.aa);
		//Cannot make a static reference to the non-static field Constructor__NonStatic__Blocks.aa
		
				System.out.println();
			
		System.out.println(b);
	//	System.out.println(c.b);   //b cannot be resolved or is not a field
    //	System.out.println(Constructor__NonStatic__Blocks.b); //b cannot be resolved or is not a field
		System.out.println(bb);
		   // means static variable ko hum directly likhskte hain inside main().
		System.out.println(c.bb);	
		System.out.println(Constructor__NonStatic__Blocks.bb);
		
	// MEANS STATIC KO HUM +REFERENCE varible SE BHI CALL KRSKTE HAIN.	
		
		
		
	}
	public  void add() {
		System.out.println(10+20);
	}
                                                       */
	
//	    UNSUCCESFULL constructor OVERLOADING BECAUSE 3RD RULE..difference in datatype(!=variable) not follows.
//	
//	Constructor__NonStatic__Blocks(int a){
//		
//	}
//	Constructor__NonStatic__Blocks(int a,int b){
//		
//	}
//	Constructor__NonStatic__Blocks(int b,int a){
//		
//	}
	
	
	
/*	
	
	
	static int a=10;
	static int b=20;
	int c=30;
	int d=40;
	
	public static void add() {
		System.out.println("static add()");
	}
	public void sub() {
		System.out.println("non static sub()");
	}
	
	public static void main(String [] args) {
		int e=50;
		//static int f=60;  //    Illegal modifier for parameter f; only final is permitted
		   // means inside main method apart from normal ,final is allowed.
		int f=60;
		
	
//	public static void add2() {
//		//	- void is an invalid type for the variable add2.
//		//	- Syntax error on token "void", record expected.
//		
//	}
//	public void sub2() {
//		// Syntax error on token "void", record expected.
//	}
//	    MEANS INSIDE MAIN METHOD WE CANNOT WRITE ANY METHOD..


	
		System.out.println(a);
		System.out.println(b);        // already done variable all things with class & reference.
	//	System.out.println(c);
	//	System.out.println(d);   // because non static
		System.out.println(e);
		System.out.println(f);
		
		//System.out.println(c.a);.....cannot make static...why vy reference we call both also..
		  // because till this line reference is not created...after reference line...then it works 
		
		Constructor__NonStatic__Blocks c= new Constructor__NonStatic__Blocks();
		
		System.out.println(c.a);      // see noew it works.
		
		Constructor__NonStatic__Blocks.add();
		c.add();
		// means STATIC METHOD KO BHI HUM STATIC REFERENCE SE CALL KRSKTE HAIN.
		
		c.sub();
		//Constructor__NonStatic__Blocks.sub();   ..cannot make static..
		   // but...non static ko mandatory by refernce only ..we can call..not by class name.
	
	
	// CLEAR THE CONCEPT OF STATIC ,NON-STATIC....VARIBLE/METHODS..
		  // when create reference how to call..everything is here and same.
	
	
	}
	
	
	                                     */
	
	
/*	
	
	           // JUST FOR PRACTICE...
	public static void main (String[]args) {
		add();  
		Constructor__NonStatic__Blocks.add();
				System.out.println();
				System.out.println();
		Constructor__NonStatic__Blocks c=new Constructor__NonStatic__Blocks();
				c.add2();
			//	c.add();     i know also works.
				
	}
	
				// without public... bhi answer same in static concept..
	static void add() {
		sub();
	//	Constructor__NonStatic__Blocks.sub();    also correct
		System.out.println("without public ...static add()");
	}
	static void sub() {
		System.out.println("inside add ..without public...static sub()");
	}
	
	           //  without public ...bhi answer same in non-static conceot.
	void add2() {
		sub2();
		//Constructor__NonStatic__Blocks.sub2();.....ofcourese..cannot make static...error.
		//c.sub2();  also error  //c cannot be resolved
		System.out.println("without static,public...add2()");
	}
	void sub2() {
		System.out.println("inside add2 without static,public...sub2()");
	}
	
	                                                        */
	
	
	// ********** C O N S T R U C T O R      I N I T I A L I Z A T I O N   *********

	
	      // 1st question.
	
/*	
	 static int a; //default=0 here..
	 int b=15;     // int b; O/P same 30 ...{{only print parametrized constructor value}}  
	 										//   for that varible u create custom constructor.like a or b.
	 
	 
	 
	 
	 // ofcourse its only for non static variable..
	 //............no its works for static also..................SEE
//	 Constructor__NonStatic__Blocks(int a) {
//			
//			this.a=a;
//		}
//	 
//	 
//	 public static void main(String []args) {
//			
//			int a=12;
//	 Constructor__NonStatic__Blocks c= new Constructor__NonStatic__Blocks(30);	
//		System.out.println(c.b);
//		// but directly c.b {..or any..} is incorrect..Syntax error, insert "VariableDeclarators" to complete LocalVariableDeclaration
//		System.out.println(c.a);
//		System.out.println(a);
//		System.out.println(Constructor__NonStatic__Blocks.a);
//	      //        OUTPUT----15 30 12 30. 
//	 }
	 
	 
	 
	 
	 
	        
	Constructor__NonStatic__Blocks(int b) {
		
			this.b=b;
		}
	public static void main(String []args) {
		
		int a=12;     // for local variable ..if value not initialize then show error in RTE.
		//& also inside main() same name variable we give...int =a ; is correct...no duplicate error come.
		
	//	Constructor__NonStatic__Blocks c= new Constructor__NonStatic__Blocks(); 
	//	error--The constructor Constructor__NonStatic__Blocks() is undefined
	//	means if u make custom constructor then mendatory u have to pass the value
		
	//	Constructor__NonStatic__Blocks c= new Constructor__NonStatic__Blocks(b);
	// error--Cannot make a static reference to the non-static field b..
	// chutiye u have to pass value ....not variable gandu.. 	
		
		
		Constructor__NonStatic__Blocks c= new Constructor__NonStatic__Blocks(30);	
		System.out.println(c.b);
		// but directly c.b {..or any..} is incorrect..Syntax error, insert "VariableDeclarators" to complete LocalVariableDeclaration
		System.out.println(c.a);
		System.out.println(a);
		System.out.println(Constructor__NonStatic__Blocks.a);
		 //   OUTPUT---30 0 12 0
	}                                                               */
	
	
	      // 2nd Question
/*
		String name;
		double salary;
		int Eid;
		
		public Constructor__NonStatic__Blocks(String a,double b,int c) {
			this.name=a;   // or String name=a; both correct...but show value not used..
			salary=b;
			Eid=c;	       // this.Eid=c;  both are same ..** with OR without {{this}} keyword.
		}
		
		public static void main(String[]args) {
		//	Constructor__NonStatic__Blocks obj =new Constructor__NonStatic__Blocks(null, 0, 0); same concept pass value..
			Constructor__NonStatic__Blocks E1 =new Constructor__NonStatic__Blocks("Adi", 736363, 28);
			Constructor__NonStatic__Blocks E2 =new Constructor__NonStatic__Blocks("Ankit", 9999999, 25);
			Constructor__NonStatic__Blocks E3 =new Constructor__NonStatic__Blocks("Aditya", 736363244, 28);
			Constructor__NonStatic__Blocks E4 =new Constructor__NonStatic__Blocks("allOther", 72424, 24);
			
			
	// 1st method to print/display.		
			System.out.println(E1.name);    // != (E1.a)..error..a cannot be resolved or is not a field.
			System.out.println(E1.salary);
			System.out.println(E1.Eid);
			System.out.println(E2.name);
			System.out.println(E2.salary);
			System.out.println(E2.Eid);
			System.out.println(E4.name);
			System.out.println(E4.salary);
			System.out.println(E4.Eid);
		//or
			System.out.println(E1.salary+"  "+ E1.name+"  "+E1.Eid+"  ");
			
	// 2nd method...smart method....create method name display and call everytime
			System.out.println();
			
			E1.displayaaa();
			E2.displayaaa();
			E4.displayaaa();
						
		}
	public void displayaaa() {  // if --	public static void display() { then error inside..cannot make static..
		System.out.println(name+"  "+salary+"  "+"  "+Eid);  
		// != E1.name+"  "+E1.salary.....otherwise everytime it prints E1 details.
	}

	
	
	
		
//	        // ***to automatically create this constructor for field...***
		
//	//  right click empty line >> go to source >> click on constructor using fields.
//	public Constructor__NonStatic__Blocks(String name, double salary, int eid) {
//		super();
//		this.name = name;
//		this.salary = salary;............always created outside main ()..as expected
//		Eid = eid;
//	}                                      // also super() is coming..          */
	
	
	
		// ******************  B L O C K S  *********************
		      //------------- S  T  A  T  I  C  ------------------

/*		
		static int a;  // or a=11;  OUTPUT-->>  will be the same...20...& then updated then 50.
		int b;

		static {
										System.out.println(a);//o/p--0   if a=11 then here o/p=11..& ALL SAME.
			a=20;  //if write b=any; ..Cannot make a static reference to the non-static field b..
										System.out.println(a);
		}
		static {
			System.out.println("before main method");
		}
				
		public static void main(String[] args) {		
			System.out.println(" main method");
			System.out.println(Constructor__NonStatic__Blocks.a);
			System.out.println(a);
			add();			
		}
				
		static {
			System.out.println("After main method");
										System.out.println(a);
		}
		
	// FIRST STATIC BLOCK EXECUTE THEN MAIN()....NOT DEPEND UPON SEQUENCE WRITTEN..all blocks execute first in sequence.	
		
		static {
			a=30;
		}
		
				// & if we have (static) methods then ofcourse--=staticBlocks--->main()-->method ..acc to sequence.
							public static void add() {  // inside static block we dont write non static method..but here we write.
								System.out.println(a+a);  //  (dont write a+b..because b is non static.)
							}
		                    // O/P----30+30  0r  50+50===>>adi --100..correct hain...because after all static blocks ,main() execute.
		static {
			
			a=40;
		}
		static {
			System.out.println(a);
			a=50;
		}
		                                              */
		
//         --------------- N  O  N      S  T  A  T   I  C -------------------	
		
		// staticBlocks-->>main()--->>V+method(static)--->>NON STATIC BLOCKS--->>v+METHODS(NON STATIC).
	
	
	
	//  ----------1st Question
/*	
		static {
			System.out.println("static 1");
		}
		{
			System.out.println("Non static 1");
		}     // as object create it also automatically execute..like static block..no need to call.
		
		public static void main(String[] args) {
			System.out.println("Start");
			// O/P---static 1    start.
			Constructor__NonStatic__Blocks c=new Constructor__NonStatic__Blocks();
			// O/P---static 1    start  Non static 1.
			System.out.println("end");
			// O/P---static 1    start   Non static 1   end.
						
		}                                   */
		
	
	// 2nd question	
		
/*		static {
			System.out.println("SB-1");
		}
		
		{
				System.out.println("NSB-1");
			}
		
		 static{
				System.out.println("SB-2");
			}
		
		 {
				System.out.println("NSB-2");
			}
		
		static {
			System.out.println("SB-3");
		}
		
		 {
				System.out.println("NSB-3");
			}
		
		 public static void main(String[] args) {
			Constructor__NonStatic__Blocks a1=new Constructor__NonStatic__Blocks();
			System.out.println("hi");
			Constructor__NonStatic__Blocks a2=new Constructor__NonStatic__Blocks();
			// ofcourse when object create...all non static blocks execute..
			//  i.e.... no. of times/object created....that many times all non static blocks execute.
			Constructor__NonStatic__Blocks a3=new Constructor__NonStatic__Blocks();
			
		}                                  */
		
		
		
	//  3rd question	-----stack overflow in blocks.	
	
/*		static {
			System.out.println("SB-1");
		}
		
		{
			Constructor__NonStatic__Blocks a6=new Constructor__NonStatic__Blocks();
		}   // that 425 line commented then from here stack overflow occur.
		
		static {
			System.out.println("SB-2");
		}
	
		static {  //  if this commented..then "hello"  also printed.
			Constructor__NonStatic__Blocks a5=new Constructor__NonStatic__Blocks(); //stack overflow occur.
		}//  ***** V.IMP-->> not saying... in static block write Object then stack overflow. its because of 418 line.
	
//		{
//			System.out.println("NSB-2");
//		}
//	                 THEN ALSO STACK OVERFLOW OCCURS.
//		static {
//			Constructor__NonStatic__Blocks a4=new Constructor__NonStatic__Blocks();
//		}
//	
//		{
//			Constructor__NonStatic__Blocks a7=new Constructor__NonStatic__Blocks();
//		}
	
		public static void main(String[] args) {
			System.out.println("hello");
			Constructor__NonStatic__Blocks a1=new Constructor__NonStatic__Blocks();
			System.out.println("hii");
			Constructor__NonStatic__Blocks a2=new Constructor__NonStatic__Blocks();
			Constructor__NonStatic__Blocks a3=new Constructor__NonStatic__Blocks();
		}
	
	                                              */
	
		// 4th Question.....
	
	
/*	
	static {
		System.out.println("SB-1");
	}
	
	{
		System.out.println("NSB-1");
	}
	
	static{
		Constructor__NonStatic__Blocks a5=new Constructor__NonStatic__Blocks();
	}	

	{
		Constructor__NonStatic__Blocks a8=new Constructor__NonStatic__Blocks();
		// if write then from 1st line stack overflow....why not printing SB-1..dont know.
		System.out.println("NSB-2");                     // but earlier question its printing..
	}	 
		 
	static{
		Constructor__NonStatic__Blocks a4=new Constructor__NonStatic__Blocks();
	}	 
		 
	{
		System.out.println("NSB-3");
	}	 
		 
	public static void main(String[] args) {
		Constructor__NonStatic__Blocks a1=new Constructor__NonStatic__Blocks();
		System.out.println("hi");
		Constructor__NonStatic__Blocks a2=new Constructor__NonStatic__Blocks();
		Constructor__NonStatic__Blocks a3=new Constructor__NonStatic__Blocks();
	}	 
		 
	//Adi write OUTPUT by tracing-->>	 SB-1 NSB-1 NSB-2 NSB-3  NSB-1 NSB-2 NSB-3 hi  NSB-1 NSB-2 NSB-3  NSB-1 NSB-2 NSB-3
	
	// correct is-->> SB-1 NSB-1 NSB-2 NSB-3  NSB-1 NSB-2 NSB-3  NSB-1 NSB-2 NSB-3 hi  NSB-1 NSB-2 NSB-3  NSB-1 NSB-2 NSB-3 NSB-1 NSB-2 NSB-3 hi  NSB-1 NSB-2 NSB-3  NSB-1 NSB-2 NSB-3
		 
		                                             */
		 
		
	
}
