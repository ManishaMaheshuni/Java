package box6;

import java.util.Scanner;

public class Trump {
  public static void main(String[] args) {
	
	  Scanner sc = new Scanner(System.in);
	  System.out.println("Enter the number to print table");
	  int num = sc.nextInt();
	  
	  int i=1;
	  while(i<=10)
	  {
		  System.out.println(num+" X "+i+" = "+(num*i));
		  i++;
	  }
}
}
