package box33;

import java.io.File;
   //program to delete a file if it exists
public class Dholakpur {
   public static void main(String[] args) {
	
	   File f1 = new File("C:\\Thala\\Kela.pdf");
	   
	   if(f1.exists()) {
		  f1.delete() ;
		  System.out.println("File deleted Successfully");
	   }else {
		   System.out.println("File Not Found");
	   }
}
}
