
public class Method___4Types {
			static int a=300000000;   //  sysou(a)--10;..sysou(Method___4Types.a)---30000000    both works;
					int b=26735256;  // sysou(b).   error  ->.Cannot make a static reference to the non-static field b.
	
	
/*	

	public static void add() {
		System.out.println(10+20);
	}
	
	public static void main(String []args) {
		
			System.out.println("************ Without RT without FA ***********");
			System.out.println("     start");
			//System.out.println(Method___4Types.add());
			// the method println(boolean) in the type PrintStream is not applicable for the arguments (void)
			
			
			sub();
			Method___4Types.add();    // add();  both works same. 
			System.out.println("end");
			
			
			
			System.out.println("    start 2----method inside method   ");
			add2();
			sub2();
			mul2();
			div2();
			
			
			
			System.out.println("    start 3-----stack overflow error  ");
			add3();
			sub3();
			mul3();
			
			
			
			
	}
	
	public static void sub() {
		System.out.println(200-188);
	}
	
	
	

	public static void add2() {
		sub2();
		System.out.println(1+1);
	}                                             // OR 
	public static void sub2() {                         //  classname.method();
		System.out.println(20-16);
	}
	public static void div2() {
		mul2();
		System.out.println(100/20);
	}
	public static void mul2() {
		System.out.println(2*3);	
	}
 	
	
	
	
	
	public static void add3() {
		System.out.println(50+20);
	}
	public static void sub3() {
		Method___4Types.mul3();
		System.out.println(20-10);
	}
	public static void div3() {
		Method___4Types.sub3();
	}	
	public static void mul3() {
		Method___4Types.div3();
		
	}
	                                                              
	                                                  */
	
/*	
	public static void add(int a,int b) {
		//int c =a; c=b;
		int c= a+b;
		System.out.println(c);
	}
	
	public static void main (String []args) {
		
		System.out.println("*************  without RT with FA ************");
		System.out.println("    start ");
		add(00,10);
		add(10,10);
		add(20,10);
		
		
		System.out.println();
		System.out.println(" find A.of Circle using method dont have return type but have Formal Argument");
		circle(7);
		circle(14);
		
		System.out.println(" find **.of *** using method dont have RT bu have FA.");
		something(4,6,8);   //or 8.0..its widening int to double. implicitly.
		
    //	something(4.0,6,8.0 or 8);	
	//	The method something(int, int, double) in the type Method___4Types
	//	is not applicable for the arguments (double, int, double)
		something(4,6,8);
	}
	
	public static void circle(int a) {
//	float,	double c=(22/7);  **** BECAUSE TAKE Value 3.0 not 3.14.;
		// therefore sir told to write in float in value i.e. 3.14.
		
		double c= 3.14579353 * a*a;
		System.out.println(c);
	}
	public static void something(int a,int b,double c) {
		double d= (0.5)*(a+b)*c;   // **** if  do ( 1/2 ) then here 0.5 becomes 0.0 and answer 0.0 everytime.
		System.out.println(d);
		
	}
	                                          */
	
	

/*
	
	public static void main (String []args) {
		System.out.println();
		System.out.println("************  with RT without FA ***********");
				
		System.out.println("   start ");
		System.out.println(Method___4Types.add());  // println is not applicable for void argument
														// but here argument is int therefore applicable.
		
		
		
		
		int d= add();
		System.out.println(d);
		
		
		
	}
	
	public static int add(){
		System.out.println(" inside also prints");
		int a=10; int b=20;
		int c=a+b;
		return c;
	}
	                                                                   */
	
	
	
	public static void main(String []args) {
		System.out.println("*********** with RT with FA ************");
		
		//add();//	The method add(int, int) in the type Method___4Types is not applicable for the arguments ().
		add(23,55);  // to print int arg..sysou.
		System.out.println(add(23,55));
		
		System.out.println(23/4);  // 5 not 5.7    // dont take after decimal in calculation.
		
		
		sub(15,4);  // o/p--prints inside method sysou.....if here sysou then 
					// again prints 3 or whole method 3,3.0,3.....let see
		
		System.out.println(sub(15,4));  // it prints 3,3.0,3,11also because now return c(15-4)..
		
		
		
		
		
		
		
		System.out.println("             2nd start---   till now concept  with/without RT   ");
		int a=10;
		add2();
		System.out.println(add2(10,20,30));
		System.out.println(add2(20));
		add2(200,3000);
		System.out.println(a);  //10
		
		// but if write.....then global win not local.
		System.out.println(Method___4Types.a);  //3000000
		
		
		add2(10,20,40);     // not printed ..
		
		//0/p---600,60,40,3200,10{because local win over Global variable(see 3rd line) within bracket},70(not printed)
		
		
		
		
		
		
		
		
		System.out.println("             3rd STARt----   some question");

		System.out.println(" WAJP to finf A.of Trapezium using method with RT and using FA ?");
		Method___4Types.Trapezium(10 ,20,30);
		double woo =	Method___4Types.Trapezium(10 ,20,30);
		System.out.println(woo);
	
	
	
	
	}
	
	     // 3rd START
	private static double Trapezium(int i, int j, int k) {
	// TODO Auto-generated method stub
		double c=0.5*(i+j)*k;            // if write sysou(c)..then again prints...acc to condition
		return c;
	
}

	
	
	
//  START-1st.
	public static int add(int a,int b) {
		int c= a+b;
		return c;
	}
	public static double sub(int a,int b) {
		int c =a-b;
		int d=a/b;
		double e=a/b;
		System.out.println();
		System.out.println(d);
		System.out.println(e);
		System.out.println(15/4);   //  in java ,divide one ,after decimal  not take..
		return c;
	}
	
	
	
	
	
//  2nd START
	public static void add2() {
		System.out.println(200+300);	
	}
	public static void add2(int a,int b) {
		int c = a+b ;
		System.out.println(c);
	}
	public static double add2(int a,double b,int c) {
	//	int e=a+b+c;  //Type mismatch: cannot convert from double to int....change int to double
		double e=a+b+c;
		return e;
	}
	public static  int add2(int a) {
		int c=a+a;
		System.out.println(c);
		return c;
	}
	
	

	
	
	
//  3rd START
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
