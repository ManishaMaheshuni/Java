package box33;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
  //write a data into a file
public class NinjaHattori {
   public static void main(String[] args) {
	
	   File f1 = new File("C://Thala//Kalia.txt");
	   FileWriter fw= null;
	   try {
		 fw = new FileWriter(f1);
		fw.write("Kese Kese Log Rehate Hai\n");
		fw.write("Kab Tak Bhagoge\n");
		fw.write("Ye Sab Kya Dhekna Pad raha hai\n");
		fw.write("Bhabi ka office kidar hai\n");
		fw.flush();
		fw.write("Ek Ka Double\n");
		fw.write("150 rupeya dega\n");
		fw.write("Jaldi Bol Panvel Nikal na hai\n");
		fw.flush();
        System.out.println("Data Written Successfully");		
	} catch (IOException e) {
		System.out.println("Handled..");
	}finally{
		 try {
			fw.close();
		 } catch (IOException e) {
			System.out.println("Handled......");
		 }
	}	   
}
}
