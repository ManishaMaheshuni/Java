 package box33;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Dhurandhar {
  public static void main(String[] args) {
	
	  File f1 = new File("C://Thala//Krish.txt");
	  
	  try {
		FileReader fr = new FileReader(f1);	  
		int n = fr.read();
		
		while(n != -1) {
			System.out.print((char)n);
			n=fr.read();
		}
		fr.close();	
	} catch (FileNotFoundException e) {
		System.out.println("Handled..");
	}catch(IOException i1) {
		System.out.println("IO Handled");
	}
}
}
