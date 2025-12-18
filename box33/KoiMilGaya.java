package box33;

import java.io.File;
  //program to rename a file
public class KoiMilGaya {
  public static void main(String[] args) {
	
	  File f1 = new File("C:\\Thala//Kela.doc");
	  File f2 = new File("C:\\Thala//Tarbuz.doc");
	  
	  boolean res = f1.renameTo(f2);
	  System.out.println(res);
	  
}
}
