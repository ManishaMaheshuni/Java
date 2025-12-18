package box33;

import java.io.File;
import java.util.Date;
  //program to print date and time of file
public class Doremon {
   public static void main(String[] args) {
	
	   File f1 = new File("C://Thala//Mango.pdf");
	   
	     long ml =  f1.lastModified();
	     
	     System.out.println(ml); //1765180818784
	     
	     Date d1 = new Date(ml);
	     System.out.println(d1);
	     System.out.println("-----or-----");
	     System.out.println(new Date(f1.lastModified()));
	    
}
}
