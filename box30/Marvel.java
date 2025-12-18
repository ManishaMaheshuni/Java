package box30;

import java.util.Scanner;

public class Marvel {
   public static void main(String[] args) {
	System.out.println("Main start");
	   Scanner sc = new Scanner(System.in);
	   System.out.println("Enter a number");
	   int n = sc.nextInt();
	   
	   String s = "Yadav";
	   int[] arr = {12,55,45,30,70,90, 80};
	   
	  try {
	   System.out.println(arr[n]);
	   System.out.println(s.charAt(n));
	   System.out.println(50/n);
	  }catch(ArrayIndexOutOfBoundsException a1) {
		 System.out.println("Beta Terrace pe ja raha hai tu"); 
	  }catch(StringIndexOutOfBoundsException s1) {
		  System.out.println("String bahar ja raha hai");
	  }catch(ArithmeticException m1) {
		  System.out.println("Gadhav Zero se divide mat kar");
	  }catch(Exception e) {
		  System.out.println("Kuch to gadbad hai Daya..");
	  }
	   
	   System.out.println("Main End");
}
}
