package box30;

import java.util.Scanner;

public class Kotak {
  public static void main(String[] args) {
	System.out.println("Kotak Bank start");
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Index number");
	int n = sc.nextInt();
	int[] arr = {23,67,80,90,45,56,62,55,22,60};
	
	try {
	System.out.println(arr[n]);
	}catch(ArrayIndexOutOfBoundsException a1) {
		System.out.println("Terrace pe ja raha hai tu.");
	}finally {
		System.out.println("Thank you for Visiting Come again");
		sc.close();
	}
	
	System.out.println("Kotak Bank End");
}
}
