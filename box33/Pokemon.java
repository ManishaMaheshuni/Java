package box33;

import java.io.*;

public class Pokemon {
  public static void main(String[] args) {
	
	  try {
		BufferedWriter fw =
				new BufferedWriter(new FileWriter("C:\\Thala//Pikachu.txt"));
		fw.write("Pika Pika..\n");
		fw.write("Charizard\n");
		fw.write("Ye Hath Muje dede Thakur\n");
		fw.write("Basanti In Kutto Ke Samne Mat Nachna\n");
		fw.close();
		System.out.println("Data Added Successfully");
		} catch (IOException e) {
		return;
	  }
}
}
