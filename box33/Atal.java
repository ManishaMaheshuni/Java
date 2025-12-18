package box33;

import java.io.*;

public class Atal {
   public static void main(String[] args) {
	  //Reading data From an Already Existing File
	   try {
		BufferedReader br = 
		 new BufferedReader(new FileReader("C://Thala//Animal.txt"));
		try {
			String s = null;
			
			while((s=br.readLine()) != null){
				System.out.println(s);
			}
			br.close();
		} 
		catch (IOException e) {
			return;
		}
	   }catch (FileNotFoundException e) {
		return;
	   }
}
}
