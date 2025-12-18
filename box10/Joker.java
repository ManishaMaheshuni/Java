package box10;

import java.util.Scanner;

public class Joker {
  public static void main(String[] args) {
	
	  Scanner sc = new Scanner(System.in);
	  System.out.println("Enter Total Rows");
	  int rn = sc.nextInt();
	  
	  System.out.println("Enter Total columns");
	  int cn = sc.nextInt();
	  
	  for(int r=1; r<=rn; r++)
	  {
		  for(int c=1; c<=cn; c++) {
			  System.out.print("😎 ");
			  try {
				Thread.sleep(40);
			} catch (InterruptedException e) {
				return;
			}
		  }
		  System.out.println();
	  }
}
}
