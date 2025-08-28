
public class Eception___throw__CE {
	public static void main(String [] args) {
		int pass=123;
		if(pass==13) {
			System.out.println("login summit");
		}
//		else
//		{
//			System.out.println("incorrect password");
//		}
//		
//		// its not showing error in else part .so,whats the use of  next steps.
//		see what happens write else part....
		//  TO HANDLE ERROR ,CREATE ONE MPRE CLASS named throwhandleclass TO USE throw.
					// i think i am getting why we do all these...if shows error then it help
		
		else
		{
			try 
			{
				throw new throwHandle_class("password is incorrect");
			}
			catch(throwHandle_class e)    // do extends RuntimeException in throwHandle_class..otherwise error
			{										//error-- no exception thrown..
				System.out.println(e.adimessage());
			}
			

		}
	
	}

}
