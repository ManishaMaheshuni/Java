package box30;

import java.util.Scanner;
public class OmkarKeAduriKahani {
   public static void main(String[] args) {
	System.out.println("Main start");
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter 1st Number");
	int a = sc.nextInt();
	System.out.println("Enter 2nd Number");
	int b = sc.nextInt();
	
	System.out.println("---------");
	
	try {
	System.out.println(a/b);
	}
	//System.out.println("-----");
	catch(ArithmeticException a1) {
		System.out.println("Gadhe Zero se Divide mat kar");
	}

	System.out.println("**************");
	System.out.println("Main End");
}
}
