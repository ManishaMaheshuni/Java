package box30;

import java.util.Scanner;

public class PoliceWalaGunda {
  public static void main(String[] args)  {
    System.out.println("Main start");
	  Scanner sc = new Scanner(System.in);
	  System.out.println("Enter Index to print character");
	  int n = sc.nextInt();
	  String s = "Kaustubh";
	  
	  try {
	  System.out.println(s.charAt(n));
	  }catch(StringIndexOutOfBoundsException s1) {
		System.out.println("String bahar ja raha hai..");  
	  }
	  System.out.println("Main End");
}
}
