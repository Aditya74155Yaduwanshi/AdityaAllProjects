import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandling {
	public static void main(String []args) {
		
		System.out.println("****  till to create a folder in java");
		
		File f =  new File("E:\\ javaFolder");  //*********if (" E:// javaFolder") then
		if(f.mkdir())								// not created and shows alredy xist.
			{										// DONT GIVE SPACE IN double quote.*****
			System.out.println("folder created");
			}
		else      // otherwise folder created everytime we run a program.
			{
			System.out.println(" already folder exist");   
			}
			
		
		
		System.out.println();	
		System.out.println("****  +++ CONTINUE now, Till to create a file inside folder  ");	
			
		//System.out.println(f.getAbsolutePath());	// to know the path of folder
		File f1=new File(f.getAbsoluteFile()+ "\\javaFile.txt");
		
//		File f2=new File(f.getAbsoluteFile()+ "\\java2ndFile.txt");
//  	 to check & create one more file in same folder 
		
		
		try { // if not try catch use ...than add throw IOexception in main()
			
//		f2.createNewFile(); to check & create one more file in same folder...CREATING FINE.
			
			 	if(f1.createNewFile()) {
			 		System.out.println(" File Created");           // so that ,if any error come
			 		}											// then execution not stop. and
			 	else {											//  catch() part will handle exception.
			 		System.out.println(" already file exist");
			 		}
			}	
		catch(IOException e)	
			{
			e.printStackTrace();
			}
			
			
		System.out.println();	
		System.out.println("****  +++ CONTINUE , to write anything/data inside a file.");	
		
	//	FileWriter fileData=new FileWriter(f1.getAbsolute());
	//	error--The method getAbsolute() is undefined for the type File
		
		try   
		
		//****** if not done in try catch block. Then we have to add throw IOException in main().
		
		{
			//System.out.println(f1.getAbsolutePath());
// ************* V.imp   to write correct path..& backward slash...otherwise error & then difficut to identify.			
		FileWriter fileData = new FileWriter("E:\\ javaFolder\\javaFile.txt");
		fileData.write(" Hi Aditya you successfully insert data inside file ");
		fileData.close();
		System.out.println("done inserting data in a file");
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		
		
		
System.out.println();		
System.out.println(" LIKE THIS CREATE MULTIPLE FILE/FOLDER & INSERT DATA ");

System.out.println();
System.out.println(" *********some method of file handling are ");
	


		System.out.println(f1.exists());
		System.out.println(f.getAbsolutePath());
		System.out.println(f.exists());
		System.out.println(f1.getName());
		System.out.println(f.getName());
		System.out.println(f.length());       // no.of letter present.
		System.out.println(f1.length());
		System.out.println(f1.canRead());
		System.out.println(f.canRead());
		System.out.println(f.canWrite());
		System.out.println(f1.canWrite());






	}
}
