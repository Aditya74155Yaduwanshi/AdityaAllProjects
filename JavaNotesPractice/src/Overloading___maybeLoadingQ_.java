
public class Overloading___maybeLoadingQ_ {
	
	
// 1st .....theory already ratle hai..

/*	
	
	public static void main(String [] args) {
		
		add();                         
		add(10);                 // checked int ko double mai done..i.e if int not then go to double.
		add(10.5);							//  but double ko int mai nhi..
		//add(20);  int hai chech o/p.
		add(10,20);
		add(10,20.35);
		add(20.35,10);
		add('a',10);     // if remove char wala then...then double..
		add(10,20.35,10);
		add(10,20,10);
		System.out.println(add(10,20,10));     //one inside sopln & 2nd is this one sopln.
		
	}

	
	
	public static void add() {
		System.out.println(" empty hai");
		}
	public static void add(int a) {
		 System.out.println(" int hai ");			
		}
	public static void add(double a) {
		System.out.println(" double hai ");
		}
	public static int add(int a,int b) {
		int c =a+b;
		System.out.println(" int int hai ");
		return c;	
		}
	public static void add(int a ,double b) {
		System.out.println(" int and double hai");
		}
	public static void add(double a,int b) {
		System.out.println(" double and innt hai ");
		}
	public static void add(char a, int b) {
		System.out.println(" char and int hai ");
		}
	public static void add(int a,double b ,int c) {
		System.out.println(" int double int ");
	}
	public static String add(int a,int b,int c) {
		String adi=" int int int hai ";
		System.out.println(adi);
		return adi;
	}
	
	                                                  */
	
// 2nd-------	
	
	public static void Add(byte a) {
		System.out.println("1");
	}
	public static void Add(short a) {
		System.out.println("2");
	}	
	public static void Add(char a) {
		System.out.println("3");
	}
	public static void Add(int a) {
		System.out.println("4");
	}
	public static void Add(long a) {
		System.out.println("5");
	}
	public static void Add(float a) {
		System.out.println("6");
	}
	public static void Add(double a) {
		System.out.println("7");
	}
	public static void Add(String a) {
		System.out.println("8");
	}
	
	
	
	
	

	public static void main (String []args) {
			Add(1);          //   never come in byte & short,,first go to
			Add(0);          //     int ->long ->float ->double.
						// by default take int...& from int to byte,short...is narrowing.
			
			
			Add('a');
			Add(4);
			Add(5l);   // or 5555555555555555555555555555 type int is out of range..error
					  // therefore convert to long by l...& otherwise by default take int.
			
			Add(6f);   // or 6.04....u have to mention  f...otherwise by default double..
			Add(7.0);
			Add("8");
			
			// O/P----4,4,3,4,5,6,7,8.
		
			
	// if commented  4 i.e int....then        go to long
			//  O/P---5,5,3,5,5,6,7,8.
			
	//  +  commented 3 i.e char....then       go to char -> int -> long	
		    //  O/P---5,5,5,5,5,6,7,8.
			
	//  +  commented 5 i.e long....then       go to long -> float			
		    //  O/P---6,6,6,6,6,6,7,8
			
	//  +  commented 6 i.e float....then       go to float -> double		
		    //  O/P---7,7,7,7,7,7,7,8	
			
		//  +  commented 7 i.e double....then    dont go to float -> String i.e 8.		
		    //  O/P---8,8,8,8,8,8,8,8		nhi hain.
		///  its  java.lang.Error: Unresolved compilation problems:
			
			
			
		
	}	
			
			
			
	
	
/*	REMEMBER FOR NON STATIC VARIABLE AND METHOD TO CALL WE HAVE TO CREATE AN OBJECT
	AND WITH THAT OBJECT REFERENCE WE WILL CALL THEM....I.E. reference.variable/method.
	Cannot make a static reference to the non-static field b...sysou(b).     
	        */
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	                                          
	
	
	
	
	
	
	
	
	
	
	
	
}
