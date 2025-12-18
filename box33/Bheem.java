package box33;

import java.io.File;
import java.io.IOException;

//Program to create new Folder and new File
public class Bheem {
   public static void main(String[] args) {
	
	   File f1 = new File("C:\\Thala");
	   boolean res =  f1.mkdir();
	   System.out.println(res); 
	   System.out.println("----------");
	   
	   File f2 = new File("C:\\Thala//Kalia.txt");
	   
	   try {
		boolean b = f2.createNewFile();
		System.out.println(b); 
	} catch (IOException e) {
		System.out.println("Handled");
	}
}
}
