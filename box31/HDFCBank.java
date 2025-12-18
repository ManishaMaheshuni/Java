package box31;

import java.util.Scanner;

public class HDFCBank  extends Object{
   public static void main(String[] args) {
	System.out.println("Main start");
	   int totalBal = 30000;
	   Scanner sc = new Scanner(System.in);
	   System.out.println("Enter the total amount u like to Withdraw");
	   int wAmt = sc.nextInt();
	   
	   if(wAmt<=totalBal) {
		System.out.println("Withdraw Successful");   
	   }else {	   
		   try {
		       throw new InsufficientDimagException();
		       //or
			   //InsufficientDimagException	n1=   new InsufficientDimagException();
			  // throw n1;		   
		   }catch(InsufficientDimagException m1) {
			   System.out.println("Tera Bap Chod ke gaya tha ke tere Ma");
		   }
	   }
	   
	   System.out.println("Main End");
}
}
