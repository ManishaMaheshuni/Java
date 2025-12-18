package box5;

import java.util.Scanner; //step 1

public class Shivam {
  public static void main(String[] args) {
	System.out.println("Main start");
	Scanner sc = new Scanner(System.in); //Scanner Object 
	                        //step 2
	
	System.out.println("Enter Your Name");
	 String s = sc.next() ;  //step 3
	 
	 System.out.println("Enter Your Age");
	 int age = sc.nextInt(); //step 3
	 
	 System.out.println("---------");
	 
	 System.out.println("Name is :"+s);
	 System.out.println("Age is :"+age);
	  
	 System.out.println("Main End");
}
}
